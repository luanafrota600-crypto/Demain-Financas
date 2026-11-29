package br.demain.financas.lancamento;

/**
 * Se o lançamento é uma entrada ou uma saída de dinheiro.
 *
 * <p>Transferências (guardar na reserva, pagar fatura) <b>não</b> são lançamentos:
 * elas ficam na entidade {@code Transferencia}, para não serem contadas como gasto.
 */
public enum TipoLancamento {

    RECEITA,

    DESPESA

}
