import { KeyValuePipe } from '@angular/common';
import { Component, inject, OnInit, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';

import { Conta, ROTULOS_TIPO_CONTA } from '../conta';
import { ContaApi } from '../conta-api';

/**
 * Formulário de conta (rota /conta-form). Serve para INSERIR e para EDITAR:
 * - /conta-form       → formulário vazio (inserção);
 * - /conta-form?id=3  → carrega a conta 3 da API (edição).
 */
@Component({
  selector: 'app-conta-form',
  imports: [FormsModule, RouterLink, KeyValuePipe],
  templateUrl: './conta-form.html',
  styles: ``,
})
export class ContaForm implements OnInit {
  private servico = inject(ContaApi);
  /** Router: permite navegar por código (voltar para a lista depois de salvar). */
  private roteador = inject(Router);
  /** ActivatedRoute: dá acesso às informações da rota atual, como o ?id=. */
  private rota = inject(ActivatedRoute);

  /**
   * A conta sendo editada. Começa com valores padrão para a inserção.
   * Os campos do formulário são ligados aos atributos com [(ngModel)].
   */
  registro = signal<Conta>(<Conta>{ tipo: 'CORRENTE', saldoInicial: 0, ativa: true });

  /** true quando estamos editando uma conta que já existe. */
  edicao = signal(false);

  protected readonly rotulos = ROTULOS_TIPO_CONTA;

  /**
   * O keyvalue pipe ordena por chave alfabeticamente. Esta função mantém a
   * ordem original em que os tipos foram declarados.
   */
  protected readonly manterOrdem = () => 0;

  ngOnInit(): void {
    // queryParamMap.get devolve a string '3' (ou null se não houver ?id=)
    const id = this.rota.snapshot.queryParamMap.get('id');
    if (id) {
      this.edicao.set(true);
      this.servico.consultarPorId(Number(id)).subscribe({
        next: resposta => this.registro.set(resposta)
      });
    }
  }

  /** Envia para a API (POST ou PUT, o serviço decide) e volta para a lista. */
  salvar(): void {
    this.servico.salvar(this.registro()).subscribe({
      complete: () => {
        alert('Conta salva com sucesso.');
        this.roteador.navigate(['/conta-list']);
      }
    });
  }
}
