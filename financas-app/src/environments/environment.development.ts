/**
 * Variáveis de ambiente de DESENVOLVIMENTO.
 *
 * Quando a aplicação roda com `ng serve`, o Angular substitui o arquivo
 * `environment.ts` por este (configuração `fileReplacements` no angular.json).
 * No código, importe sempre `environment.ts`: o Angular escolhe o arquivo certo.
 */
export const environment = {
  /** Endereço da financas-api rodando no seu notebook. */
  API_URL: 'http://localhost:9000'
};
