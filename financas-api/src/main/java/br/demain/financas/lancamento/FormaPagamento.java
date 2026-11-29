package br.demain.financas.lancamento;

/**
 * Formas de pagamento, as mesmas da planilha antiga, mais o crédito.
 *
 * <p>A forma define para onde o lançamento aponta (RN04):
 * <ul>
 *   <li>{@link #CREDITO}: o lançamento é ligado a um <b>cartão</b> e gera parcelas na fatura;</li>
 *   <li>todas as outras: o lançamento é ligado a uma <b>conta</b> e mexe no saldo dela.</li>
 * </ul>
 */
public enum FormaPagamento {

    PIX,

    DINHEIRO,

    DEBITO,

    BOLETO,

    CREDITO;

    /** Atalho para as regras de negócio: {@code true} se a forma usa cartão. */
    public boolean usaCartao() {
        return this == CREDITO;
    }

}
