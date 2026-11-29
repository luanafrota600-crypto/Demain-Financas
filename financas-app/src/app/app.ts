import { Component, signal } from '@angular/core';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';

/**
 * Componente principal (raiz) da aplicação, seletor `app-root`.
 *
 * Ele desenha a estrutura comum a todas as telas: cabeçalho, menu, área
 * principal e rodapé (ver app.html). O conteúdo de cada tela entra no
 * <router-outlet>.
 *
 * Tudo o que o template usa precisa estar em `imports`:
 * - RouterOutlet: o lugar onde o componente da rota aparece;
 * - RouterLink: navegação interna sem recarregar a página;
 * - RouterLinkActive: adiciona uma classe CSS ao link da página atual.
 */
@Component({
  selector: 'app-root',
  imports: [RouterOutlet, RouterLink, RouterLinkActive],
  templateUrl: './app.html',
  styles: ``
})
export class App {
  /** Título do cabeçalho. É um signal: se mudar, a tela atualiza sozinha. */
  protected readonly titulo = signal('Demain Finanças');

  /** Controla se o menu está aberto no celular (no computador ele fica sempre visível). */
  protected readonly menuAberto = signal(false);

  /** Abre/fecha o menu no celular. `update` calcula o novo valor a partir do atual. */
  alternarMenu(): void {
    this.menuAberto.update(aberto => !aberto);
  }

  /** Fecha o menu depois que uma opção é escolhida (no celular). */
  fecharMenu(): void {
    this.menuAberto.set(false);
  }
}
