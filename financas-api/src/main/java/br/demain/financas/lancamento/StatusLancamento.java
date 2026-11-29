package br.demain.financas.lancamento;

/**
 * Situação de um lançamento (RN06).
 */
public enum StatusLancamento {

    /** Ainda vai acontecer: conta a pagar, recorrência futura. Entra só no "planejado". */
    PREVISTO,

    /** Aconteceu de fato. Entra no saldo e nos relatórios "real". */
    EFETIVADO,

    /** Foi desfeito (exclusão lógica). Não entra em nenhum cálculo, mas fica no histórico. */
    CANCELADO

}
