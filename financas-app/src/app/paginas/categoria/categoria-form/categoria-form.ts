import { KeyValuePipe } from '@angular/common';
import { Component, inject, OnInit, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';

import { Categoria, ROTULOS_GRUPO_CATEGORIA } from '../categoria';
import { CategoriaApi } from '../categoria-api';

/**
 * Formulário de categoria (rota /categoria-form), para inserir e editar.
 * Mesma lógica do ContaForm (../../conta/conta-form/conta-form.ts).
 */
@Component({
  selector: 'app-categoria-form',
  imports: [FormsModule, RouterLink, KeyValuePipe],
  templateUrl: './categoria-form.html',
  styles: ``,
})
export class CategoriaForm implements OnInit {
  private servico = inject(CategoriaApi);
  private roteador = inject(Router);
  private rota = inject(ActivatedRoute);

  /** Nova categoria começa como "gasto não essencial", o grupo mais comum. */
  registro = signal<Categoria>(<Categoria>{ grupo: 'NAO_ESSENCIAL', ativa: true });
  edicao = signal(false);

  protected readonly rotulos = ROTULOS_GRUPO_CATEGORIA;
  protected readonly manterOrdem = () => 0;

  ngOnInit(): void {
    const id = this.rota.snapshot.queryParamMap.get('id');
    if (id) {
      this.edicao.set(true);
      this.servico.consultarPorId(Number(id)).subscribe({
        next: resposta => this.registro.set(resposta)
      });
    }
  }

  salvar(): void {
    this.servico.salvar(this.registro()).subscribe({
      complete: () => {
        alert('Categoria salva com sucesso.');
        this.roteador.navigate(['/categoria-list']);
      }
    });
  }
}
