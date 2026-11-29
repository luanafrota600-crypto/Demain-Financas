import { KeyValuePipe } from '@angular/common';
import { Component, inject, OnInit, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';

import { BarraComandos } from '../../../compartilhado/componentes/barra-comandos/barra-comandos';
import { Categoria, GrupoCategoria, ROTULOS_GRUPO_CATEGORIA } from '../categoria';
import { CategoriaApi } from '../categoria-api';

/**
 * Tela de listagem de categorias (rota /categoria-list).
 *
 * Funciona como a ContaList (../../conta/conta-list/conta-list.ts), com um
 * filtro a mais: o grupo (receita, essencial, não essencial).
 */
@Component({
  selector: 'app-categoria-list',
  imports: [BarraComandos, RouterLink, FormsModule, KeyValuePipe],
  templateUrl: './categoria-list.html',
  styles: ``,
})
export class CategoriaList implements OnInit {
  private servico = inject(CategoriaApi);

  registros = signal<Categoria[]>([]);
  mostrarInativas = signal(false);

  /** Grupo selecionado no filtro. '' significa "todos os grupos". */
  grupo = signal<GrupoCategoria | ''>('');

  private termoBusca = '';

  protected readonly rotulos = ROTULOS_GRUPO_CATEGORIA;
  protected readonly manterOrdem = () => 0;

  ngOnInit(): void {
    this.consultar();
  }

  consultar(termoBusca?: string): void {
    if (termoBusca !== undefined) {
      this.termoBusca = termoBusca;
    }
    const ativa = this.mostrarInativas() ? undefined : true;
    // '' vira undefined: o parâmetro grupo não é enviado e a API traz todos
    const grupo = this.grupo() || undefined;

    this.servico.consultar(this.termoBusca, grupo, ativa).subscribe({
      next: resposta => this.registros.set(resposta)
    });
  }

  alterarGrupo(valor: GrupoCategoria | ''): void {
    this.grupo.set(valor);
    this.consultar();
  }

  alternarInativas(valor: boolean): void {
    this.mostrarInativas.set(valor);
    this.consultar();
  }

  remover(item: Categoria): void {
    if (confirm(`Desativar a categoria "${item.nome}"? Os lançamentos antigos continuam com ela.`)) {
      this.servico.remover(item.id).subscribe({
        complete: () => this.consultar()
      });
    }
  }

  reativar(item: Categoria): void {
    this.servico.salvar({ ...item, ativa: true }).subscribe({
      complete: () => this.consultar()
    });
  }
}
