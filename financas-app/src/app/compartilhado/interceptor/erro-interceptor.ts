import { HttpErrorResponse, HttpInterceptorFn } from '@angular/common/http';
import { catchError, throwError } from 'rxjs';

/**
 * Interceptador de erros HTTP.
 *
 * Todas as requisições feitas com o HttpClient passam por aqui. Se a resposta
 * vier com erro, mostramos UMA mensagem amigável, num só lugar, em vez de
 * repetir o tratamento em cada componente.
 *
 * Fluxo: componente → interceptador → API → interceptador → componente.
 *
 * Registrado em app.config.ts com `withInterceptors([erroInterceptor])`.
 */
export const erroInterceptor: HttpInterceptorFn = (req, next) => {
  // next(req) envia a requisição adiante e devolve um Observable com a resposta.
  // pipe(catchError(...)) captura qualquer erro dessa resposta.
  return next(req).pipe(
    catchError((erro: HttpErrorResponse) => {
      alert(mensagemPara(erro));
      // Repassa o erro, para que o componente também possa tratá-lo se quiser
      return throwError(() => erro);
    })
  );
};

/**
 * Traduz o código de status HTTP em uma mensagem para o usuário.
 * Na fase 3, a API passará a devolver mensagens de validação detalhadas,
 * e elas serão exibidas aqui.
 */
function mensagemPara(erro: HttpErrorResponse): string {
  switch (erro.status) {
    case 0:
      // Status 0 = o navegador nem conseguiu falar com a API
      return 'Não foi possível conectar à API. Verifique se a financas-api está rodando na porta 9000.';
    case 400:
      return 'Requisição inválida. Confira os dados informados.';
    case 404:
      return 'Registro não encontrado.';
    case 409:
    case 500:
      // Hoje um nome repetido (RN01) cai aqui, como erro do banco
      return 'Não foi possível salvar. Verifique se já existe um registro com esse nome.';
    default:
      return `Falha na requisição (erro ${erro.status}).`;
  }
}
