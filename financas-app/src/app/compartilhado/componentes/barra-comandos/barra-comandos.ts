import { Component, input, output } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';

/**
 * Barra de comandos compartilhada pelas telas de listagem:
 * botão "Adicionar" + campo de busca.
 *
 * É o mesmo componente do SGCM. Ele é reutilizável porque NÃO sabe nada da
 * tela que o usa: recebe e devolve informações pelas funções input() e output().
 *
 *   <app-barra-comandos
 *     linkForm="/conta-form"              ← entrada: para onde o "Adicionar" leva
 *     (eventoBusca)="consultar($event)">   ← saída: avisa o termo digitado
 *   </app-barra-comandos>
 */
@Component({
  selector: 'app-barra-comandos',
  imports: [RouterLink, FormsModule],
  templateUrl: './barra-comandos.html',
  // Estilos encapsulados: só afetam o template deste componente
  styles: `
    div#comandos {
      display: flex;
      flex-wrap: wrap;
      gap: 0.75rem;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 1rem;
    }

    input[type=search] {
      flex: 1 1 14rem;
      max-width: 22rem;
    }

    @media print {
      div#comandos { display: none; }
    }
  `,
})
export class BarraComandos {
  /** Entrada: rota do formulário aberto pelo botão "Adicionar". */
  linkForm = input<string>();

  /** Saída: evento emitido com o termo de busca. */
  eventoBusca = output<string>();

  /**
   * Só busca com 3 ou mais letras, ou quando o campo é limpo (para voltar a
   * mostrar tudo). Isso evita uma requisição a cada tecla.
   */
  buscar(termoBusca: string): void {
    if (termoBusca.length >= 3 || termoBusca.length == 0) {
      this.eventoBusca.emit(termoBusca);
    }
  }
}
