# financas-app

Front-end do **Demain Finanças**, feito em **Angular 21** (componentes standalone, signals e controle de fluxo `@if`/`@for`), seguindo o padrão do `sgcmapp` da disciplina Frameworks Front-end.

## Rodar

```bash
npm install     # só na primeira vez (baixa as dependências para node_modules/)
ng serve        # ou: npm start
```

Abra <http://localhost:4200>. A `financas-api` precisa estar rodando na porta 9000.

## Estrutura

```text
src/
├── environments/                 URL da API (desenvolvimento e produção)
├── styles.css                    estilos globais (cores, layout, tabelas, celular)
└── app/
    ├── app.ts / app.html         layout base: cabeçalho, menu, <router-outlet>, rodapé
    ├── app.routes.ts             rotas (URL → componente)
    ├── app.config.ts             HttpClient, interceptador, rotas, idioma pt-BR
    ├── compartilhado/
    │   ├── componentes/barra-comandos/   botão "Adicionar" + busca (input/output)
    │   └── interceptor/erro-interceptor.ts   mensagens de erro HTTP num só lugar
    └── paginas/
        ├── conta/
        │   ├── conta.ts          tipos (type Conta, union TipoConta, rótulos)
        │   ├── conta-api.ts      serviço que chama a API (/conta/...)
        │   ├── conta-list/       tela de listagem
        │   └── conta-form/       tela de inserção/edição
        └── categoria/            mesma estrutura de conta
```

## Como uma tela funciona (exemplo: lista de contas)

1. O usuário acessa `/conta-list`. O **Router** desenha o componente `ContaList` no `<router-outlet>`.
2. No `ngOnInit()`, o componente chama `ContaApi.consultar()`.
3. O serviço usa o **HttpClient** para fazer `GET http://localhost:9000/conta/consultar?ativa=true`.
4. A requisição passa pelo **interceptador**. Se der erro, ele mostra a mensagem.
5. A resposta chega no `subscribe`, que atualiza o **signal** `registros`.
6. O template percebe a mudança do signal e o `@for` redesenha a tabela.
