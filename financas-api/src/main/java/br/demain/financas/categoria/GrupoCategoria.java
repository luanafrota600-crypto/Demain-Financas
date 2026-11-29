package br.demain.financas.categoria;

/**
 * Grupos de categoria, os mesmos blocos da aba CATEGORIAS da planilha antiga.
 *
 * <p>O grupo permite, por exemplo, mostrar no resumo do mês quanto foi gasto
 * com o essencial e quanto com o não essencial.
 */
public enum GrupoCategoria {

    /** Entradas de dinheiro (salário, renda extra...). */
    RECEITA,

    /** Gastos necessários (internet, moto, farmácia...). */
    ESSENCIAL,

    /** Gastos que poderiam ser evitados (lazer, streaming, lanches...). */
    NAO_ESSENCIAL

}
