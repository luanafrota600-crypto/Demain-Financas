package br.demain.financas.fatura;

/**
 * Ciclo de vida de uma fatura (RN12): ABERTA → FECHADA → PAGA.
 */
public enum StatusFatura {

    /** Ainda recebe compras (antes do dia de fechamento). */
    ABERTA,

    /** Já fechou e aguarda pagamento. */
    FECHADA,

    /** Foi paga (existe uma transferência ligada a ela). */
    PAGA

}
