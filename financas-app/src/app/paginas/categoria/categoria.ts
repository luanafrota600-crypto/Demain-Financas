/**
 * Tipos de dados de Categoria, espelhando a entidade `Categoria` do back-end.
 * A explicação sobre `type` e union types está em ../conta/conta.ts.
 */

/** Valores do enum `GrupoCategoria` do back-end (mantenha sincronizado). */
export type GrupoCategoria = 'RECEITA' | 'ESSENCIAL' | 'NAO_ESSENCIAL';

export type Categoria = {
  id: number;
  nome: string;
  grupo: GrupoCategoria;
  ativa: boolean;
};

/** Textos amigáveis de cada grupo, na ordem em que aparecem na tela. */
export const ROTULOS_GRUPO_CATEGORIA: Record<GrupoCategoria, string> = {
  RECEITA: 'Receita',
  ESSENCIAL: 'Gasto essencial',
  NAO_ESSENCIAL: 'Gasto não essencial'
};
