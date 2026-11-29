import { ApplicationConfig, LOCALE_ID, provideBrowserGlobalErrorListeners } from '@angular/core';
import { registerLocaleData } from '@angular/common';
import { provideHttpClient, withInterceptors } from '@angular/common/http';
import { provideRouter } from '@angular/router';
import localePt from '@angular/common/locales/pt';

import { routes } from './app.routes';
import { erroInterceptor } from './compartilhado/interceptor/erro-interceptor';

/**
 * Registra as regras de formatação do português (vírgula decimal, "R$" etc.).
 * Sem isso, o pipe `currency` mostraria "BRL 1,234.56" em vez de "R$ 1.234,56".
 */
registerLocaleData(localePt);

/**
 * Configuração global da aplicação: os "providers" são serviços disponíveis
 * para toda a aplicação.
 */
export const appConfig: ApplicationConfig = {
  providers: [
    // Mostra no console erros não tratados
    provideBrowserGlobalErrorListeners(),

    // Rotas da aplicação (ver app.routes.ts)
    provideRouter(routes),

    // HttpClient para falar com a API, com o interceptador de erros registrado
    provideHttpClient(withInterceptors([erroInterceptor])),

    // Idioma padrão dos pipes (date, currency, number): português do Brasil
    { provide: LOCALE_ID, useValue: 'pt-BR' }
  ]
};
