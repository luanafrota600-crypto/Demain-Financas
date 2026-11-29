import { CurrencyPipe } from '@angular/common';
import { Component, inject, OnInit, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';

import { BarraComandos } from '../../../compartilhado/componentes/barra-comandos/barra-comandos';
import { Conta, ROTULOS_TIPO_CONTA } from '../conta';
import { ContaApi } from '../conta-api';

/**
 * Tela de listagem de contas (rota /conta-list).
 *
 * Responsabilidades:
 * - carregar as contas da API ao abrir a tela (ngOnInit);
 * - refazer a consulta quando o usuário busca ou marca "mostrar inativas";
 * - desativar e reativar contas.
 */
@Component({
  selector: 'app-conta-list',
  imports: [BarraComandos, RouterLink, FormsModule, CurrencyPipe],
  templateUrl: './conta-list.html',
  styles: ``,
})
export class ContaList implements OnInit {
  private servico = inject(ContaApi);

  /** Lista exibida na tabela. Um signal: ao chamar set(), a tabela se redesenha. */
  registros = signal<Conta[]>([]);

  /** Quando false (padrão), só as contas ativas aparecem. */
  mostrarInativas = signal(false);

  /** Último termo digitado na busca, para repetir a consulta ao mudar o filtro. */
  private termoBusca = '';

  /** Disponibiliza os rótulos para o template (ex.: CORRENTE → "Conta corrente"). */
  protected readonly rotulos = ROTULOS_TIPO_CONTA;

  /** Chamado pelo Angular logo depois que o componente é criado. */
  ngOnInit(): void {
    this.consultar();
  }

  /**
   * Busca as contas na API. Chamado ao abrir a tela, pela barra de comandos
   * (com o termo digitado) e quando o filtro de inativas muda.
   */
  consultar(termoBusca?: string): void {
    if (termoBusca !== undefined) {
      this.termoBusca = termoBusca;
    }
    // Só ativas = true; todas = undefined (o parâmetro não é enviado)
    const ativa = this.mostrarInativas() ? undefined : true;

    this.servico.consultar(this.termoBusca, ativa).subscribe({
      next: resposta => this.registros.set(resposta)
    });
  }

  /** Liga/desliga a exibição das contas inativas. */
  alternarInativas(valor: boolean): void {
    this.mostrarInativas.set(valor);
    this.consultar();
  }

  /** Desativa a conta (exclusão lógica), depois de confirmar com o usuário. */
  remover(item: Conta): void {
    if (confirm(`Desativar a conta "${item.nome}"? O histórico será preservado.`)) {
      this.servico.remover(item.id).subscribe({
        complete: () => this.consultar()
      });
    }
  }

  /**
   * Reativa uma conta: envia a mesma conta com ativa = true.
   * O spread ({ ...item }) cria uma CÓPIA do objeto, sem alterar o da lista.
   */
  reativar(item: Conta): void {
    this.servico.salvar({ ...item, ativa: true }).subscribe({
      complete: () => this.consultar()
    });
  }
}
