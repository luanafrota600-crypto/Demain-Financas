/**
 * Tipos de dados de Conta, espelhando a entidade `Conta` do back-end.
 *
 * Usamos `type` (e não `interface`) pelo mesmo motivo do curso: types são
 * "fechados". Uma segunda declaração com o mesmo nome gera erro de compilação,
 * o que deixa o código mais previsível.
 */

/**
 * Union type com os valores do enum `TipoConta` do back-end.
 * Escrever 'CORRENTI' por engano dá erro de compilação, inclusive nos templates.
 * IMPORTANTE: mantenha sincronizado com o enum Java.
 */
export type TipoConta = 'CORRENTE' | 'CARTEIRA' | 'POUPANCA' | 'INVESTIMENTO';

/** Uma conta como ela chega da API em JSON. */
export type Conta = {
  id: number;
  nome: string;
  tipo: TipoConta;
  /** Vem como número no JSON (o BigDecimal do Java é serializado como número). */
  saldoInicial: number;
  ativa: boolean;
};

/**
 * Textos amigáveis para exibir cada tipo na tela.
 * `Record<TipoConta, string>` obriga a ter um texto para CADA tipo:
 * se um novo tipo for criado e esquecido aqui, o TypeScript avisa.
 */
export const ROTULOS_TIPO_CONTA: Record<TipoConta, string> = {
  CORRENTE: 'Conta corrente',
  CARTEIRA: 'Carteira (dinheiro)',
  POUPANCA: 'Poupança / reserva',
  INVESTIMENTO: 'Investimento'
};
