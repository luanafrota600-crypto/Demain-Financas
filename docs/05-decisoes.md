# Decisões de arquitetura

Cada decisão está registrada com o **contexto** (por que foi preciso decidir), a **decisão** e as **consequências**. Esse formato é uma versão simplificada dos ADRs (*Architecture Decision Records*). Ele ajuda a lembrar, meses depois, por que algo foi feito de determinado jeito.

---

## D01 — Back-end e front-end separados

- **Contexto:** o sistema precisa ser acessado pelo computador e pelo celular.
- **Decisão:** uma **API REST** (`financas-api`) que só fornece dados em JSON, e um **front-end independente** (`financas-app`) que consome essa API. É a mesma abordagem do SGCM.
- **Consequências:** a mesma API pode atender, no futuro, um aplicativo ou o importador com IA. É preciso configurar **CORS**, porque front-end e back-end rodam em origens diferentes.

## D02 — Stack do curso

- **Contexto:** o projeto é um laboratório da especialização.
- **Decisão:** **Java 25 + Spring Boot 4** no back-end, **Angular 21** no front-end, **banco relacional**.
- **Consequências:** tudo o que for aprendido nas disciplinas pode ser aplicado diretamente. O Supabase (sugerido no início) foi descartado **como back-end**, mas pode ser usado no futuro só como banco PostgreSQL hospedado.

## D03 — Banco MySQL em desenvolvimento, via Docker

- **Contexto:** o curso usa MySQL. Instalar banco direto no sistema dá trabalho e polui a máquina.
- **Decisão:** usar **MySQL 8 em um contêiner Docker** (arquivo `docker-compose.yml` na raiz). Quem preferir pode usar um MySQL já instalado.
- **Consequências:** como usamos JPA, trocar para PostgreSQL na hospedagem exige basicamente trocar o driver e a URL (a portabilidade do ORM que o curso discute).

## D04 — Pacotes por funcionalidade

- **Contexto:** existem duas formas comuns de organizar pacotes: por camada (`controller/`, `service/`...) ou por funcionalidade (`conta/`, `categoria/`...).
- **Decisão:** **por funcionalidade**, como no SGCM (`br.ufac.sgcmapi.atendimento`). Tudo de "conta" fica em `conta/`.
- **Consequências:** quando for mexer em cartões, tudo está num só lugar.

## D05 — Valores em `BigDecimal`

- **Contexto:** `double` não representa centavos com exatidão (`0.1 + 0.2 = 0.30000000000000004`).
- **Decisão:** todo valor monetário usa **`BigDecimal`** no Java e `DECIMAL(15,2)` no banco.
- **Consequências:** contas exigem métodos (`add`, `subtract`) em vez de `+` e `-`, mas os resultados são sempre exatos.

## D06 — Exclusão lógica

- **Contexto:** dados financeiros são histórico e não devem desaparecer.
- **Decisão:** "remover" muda um campo (`ativa = false` ou `status = CANCELADO`). Mesma ideia do atendimento cancelado do SGCM.
- **Consequências:** as consultas precisam filtrar pelo campo quando quiserem só os ativos.

## D07 — Esquema do banco nesta fase: `ddl-auto=update`

- **Contexto:** o curso usa `create`, que **apaga os dados a cada reinicialização**. Como você pode começar a lançar dados reais logo, isso seria perigoso.
- **Decisão:** usar **`update`** por enquanto (o Hibernate cria tabelas e colunas novas sem apagar dados). O `data.sql` usa IDs fixos, e as inserções repetidas simplesmente falham sem parar a aplicação (`continue-on-error`).
- **Consequências:** é uma solução **temporária**. Na fase 3 entra o **Liquibase**, como ensinado em Programação Avançada Back-end, e o `ddl-auto` passa para `validate`.

## D08 — Entidades expostas diretamente na API (temporário)

- **Contexto:** o curso só apresenta DTOs na disciplina de Programação Avançada.
- **Decisão:** nesta primeira versão, os controllers recebem e devolvem as **entidades**, exatamente como o SGCM em Frameworks Back-end.
- **Consequências:** é simples de entender. Na fase 3, as entidades serão substituídas por **DTOs com records**.

## D09 — Endpoints no padrão do curso

- **Decisão:** seguir as URLs do SGCM: `/recurso/consultar`, `/recurso/consultar/{id}`, `/recurso/inserir`, `/recurso/atualizar`, `/recurso/remover/{id}`.
- **Consequências:** fica fácil comparar com o material. Mais tarde dá para discutir se vale migrar para o estilo REST "puro" (`GET /contas`, `POST /contas`...).

## D10 — Um usuário, sem autenticação até a fase 4

- **Decisão:** a API roda sem login enquanto estiver **só no seu notebook**. A autenticação com Spring Security + JWT (cookies HttpOnly, como no curso) é **obrigatória antes do deploy**.
