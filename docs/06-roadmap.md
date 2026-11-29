# Roadmap

O projeto avança em fases. Cada fase termina com algo **funcionando de ponta a ponta** (banco → API → tela), e não só com código pela metade.

## Fase 0 — Fundação ✅ (versão 0.1)

- [x] Visão, requisitos, regras de negócio e modelo de domínio (`docs/`)
- [x] Estrutura do repositório: `financas-api` + `financas-app` + `docs`
- [x] Todas as entidades e enums modelados no back-end
- [x] Configuração com `.env`, `docker-compose` do MySQL, CORS, dados iniciais

## Fase 1 — Primeiro módulo de ponta a ponta ✅ (versão 0.1)

- [x] **Contas**: consultar, buscar, inserir, editar, desativar
- [x] **Categorias**: consultar, buscar, inserir, editar, desativar
- [x] Front-end: layout, menu, rotas, barra de comandos compartilhada, interceptador de erros

**Conteúdos aplicados:** Spring Boot, JPA, Spring Data, `@Query` com JPQL, camadas, `ResponseEntity`, CORS, Angular (componentes, signals, rotas, templates, `@for`/`@if`, `HttpClient`, `input()`/`output()`, interceptadores, environments).

## Fase 2 — Cartões, lançamentos e transferências

- [ ] CRUD de **cartões**
- [ ] **Lançamentos** com regras de forma de pagamento (RN04 a RN06)
- [ ] Cálculo da **fatura** pelo fechamento (RN07)
- [ ] **Parcelamento** automático (RN08)
- [ ] **Transferências** e pagamento de fatura (RN09)
- [ ] **Saldo** da conta (RN03) e **limite disponível** (RN11)
- [ ] **Testes automatizados** das regras RN03, RN07, RN08 e RN09 (é o módulo mais delicado)

## Fase 3 — Qualidade profissional e planejamento

- [ ] **DTOs** com records (D08)
- [ ] **Bean Validation** + validador customizado (ex.: "conta ou cartão, nunca os dois")
- [ ] **Paginação** do histórico de lançamentos
- [ ] **Liquibase** substituindo o `ddl-auto` (D07)
- [ ] **Profiles** dev/prod
- [ ] **Swagger** para documentar a API
- [ ] Orçamentos, contas a pagar, recorrências, resumo mensal e relatório anual

## Fase 4 — Segurança e publicação

- [ ] **Spring Security** + JWT em cookies HttpOnly + renovação de token
- [ ] Senha criptografada (BCrypt)
- [ ] Deploy do back-end, do front-end e do banco
- [ ] **PWA** para instalar no celular

## Fase 5 — Inteligência artificial

- [ ] Lançamento por **texto livre** com confirmação
- [ ] Importação de **extrato** (CSV/OFX) com revisão
- [ ] Integração com a API de IA usando **RestClient**
