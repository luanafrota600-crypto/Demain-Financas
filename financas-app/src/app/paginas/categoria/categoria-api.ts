import { HttpClient, HttpParams } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';
import { Categoria, GrupoCategoria } from './categoria';

/**
 * Serviço de comunicação com os endpoints /categoria da API.
 * Mesma estrutura do ContaApi (../conta/conta-api.ts), onde cada parte está explicada.
 */
@Injectable({
  providedIn: 'root',
})
export class CategoriaApi {
  private http = inject(HttpClient);
  private apiUrl = `${environment.API_URL}/categoria`;

  /**
   * GET /categoria/consultar, com filtros opcionais.
   * O grupo vai como texto na URL (?grupo=ESSENCIAL) e o Spring converte para o enum.
   */
  consultar(termoBusca?: string, grupo?: GrupoCategoria, ativa?: boolean): Observable<Categoria[]> {
    let parametros = new HttpParams();

    if (termoBusca) {
      parametros = parametros.set('termoBusca', termoBusca);
    }
    if (grupo) {
      parametros = parametros.set('grupo', grupo);
    }
    if (ativa !== undefined) {
      parametros = parametros.set('ativa', ativa);
    }

    return this.http.get<Categoria[]>(`${this.apiUrl}/consultar`, { params: parametros });
  }

  consultarPorId(id: number): Observable<Categoria> {
    return this.http.get<Categoria>(`${this.apiUrl}/consultar/${id}`);
  }

  /** POST quando não há id (inserção), PUT quando há (atualização). */
  salvar(objeto: Categoria): Observable<number | void> {
    if (objeto.id) {
      return this.http.put<void>(`${this.apiUrl}/atualizar`, objeto);
    }
    return this.http.post<number>(`${this.apiUrl}/inserir`, objeto);
  }

  remover(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/remover/${id}`);
  }
}
