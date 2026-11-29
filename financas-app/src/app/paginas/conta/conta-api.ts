import { HttpClient, HttpParams } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';
import { Conta } from './conta';

/**
 * Serviço de comunicação com os endpoints /conta da API.
 *
 * Os componentes não chamam o HttpClient diretamente: chamam este serviço.
 * Assim, se a URL ou o formato da API mudar, só este arquivo muda.
 *
 * `providedIn: 'root'`: existe uma única instância, disponível em toda a aplicação.
 *
 * Os métodos devolvem um Observable: a requisição só é enviada quando o
 * componente chama `.subscribe()`.
 */
@Injectable({
  providedIn: 'root',
})
export class ContaApi {
  /** inject(): forma recomendada de injeção de dependência no Angular atual. */
  private http = inject(HttpClient);
  private apiUrl = `${environment.API_URL}/conta`;

  /**
   * GET /conta/consultar
   * @param termoBusca parte do nome (opcional)
   * @param ativa true = só ativas; undefined = todas
   */
  consultar(termoBusca?: string, ativa?: boolean): Observable<Conta[]> {
    const url = `${this.apiUrl}/consultar`;
    // HttpParams é imutável: set() devolve um NOVO objeto, por isso a reatribuição
    let parametros = new HttpParams();

    if (termoBusca) {
      parametros = parametros.set('termoBusca', termoBusca);
    }
    if (ativa !== undefined) {
      parametros = parametros.set('ativa', ativa);
    }

    return this.http.get<Conta[]>(url, { params: parametros });
  }

  /** GET /conta/consultar/{id} */
  consultarPorId(id: number): Observable<Conta> {
    return this.http.get<Conta>(`${this.apiUrl}/consultar/${id}`);
  }

  /**
   * Insere (POST) quando não há id, ou atualiza (PUT) quando há.
   * Na inserção, a API responde com o id gerado; na atualização, sem conteúdo.
   */
  salvar(objeto: Conta): Observable<number | void> {
    if (objeto.id) {
      return this.http.put<void>(`${this.apiUrl}/atualizar`, objeto);
    }
    return this.http.post<number>(`${this.apiUrl}/inserir`, objeto);
  }

  /** DELETE /conta/remover/{id}: desativa a conta (exclusão lógica). */
  remover(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/remover/${id}`);
  }
}
