package br.demain.financas.conta;

/**
 * Tipos de conta onde o dinheiro pode estar guardado.
 *
 * <p>Na planilha antiga, a "Caixinha da contribuição" e as "Saídas para investimentos"
 * apareciam como gastos. No sistema, reserva e investimento são <b>contas</b>: guardar
 * dinheiro nelas é uma transferência, e o dinheiro continua sendo seu
 * (ver docs/03-regras-de-negocio.md).
 */
public enum TipoConta {

    /** Conta bancária comum (ex.: conta do Nubank, do PicPay). */
    CORRENTE,

    /** Dinheiro em espécie. */
    CARTEIRA,

    /** Poupança ou reserva de emergência. */
    POUPANCA,

    /** Investimentos (CDB, Tesouro, caixinhas que rendem...). */
    INVESTIMENTO

}
