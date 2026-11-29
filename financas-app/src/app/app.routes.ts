import { Routes } from '@angular/router';

import { ContaList } from './paginas/conta/conta-list/conta-list';
import { ContaForm } from './paginas/conta/conta-form/conta-form';
import { CategoriaList } from './paginas/categoria/categoria-list/categoria-list';
import { CategoriaForm } from './paginas/categoria/categoria-form/categoria-form';

/**
 * Rotas da aplicação: cada caminho da URL é associado a um componente.
 * O Angular Router desenha o componente da rota atual dentro do
 * <router-outlet> (ver app.html), sem recarregar a página.
 *
 * Os formulários servem para inserir E editar: na edição, o id vai na URL
 * como parâmetro de consulta, por exemplo /conta-form?id=3.
 */
export const routes: Routes = [
  { path: 'conta-list', component: ContaList, title: 'Contas | Demain Finanças' },
  { path: 'conta-form', component: ContaForm, title: 'Conta | Demain Finanças' },
  { path: 'categoria-list', component: CategoriaList, title: 'Categorias | Demain Finanças' },
  { path: 'categoria-form', component: CategoriaForm, title: 'Categoria | Demain Finanças' },

  // Rota curinga: qualquer endereço desconhecido (inclusive o "/") vai para as contas.
  // Precisa ser a ÚLTIMA, porque as rotas são avaliadas na ordem.
  { path: '**', redirectTo: 'conta-list' }
];
