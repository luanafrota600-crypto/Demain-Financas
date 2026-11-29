# Demain Finanças

Sistema de **controle financeiro pessoal**, criado para substituir uma planilha do Excel e, ao mesmo tempo, servir de laboratório para os conteúdos da especialização (Frameworks Back-end, Frameworks Front-end e Programação Avançada Back-end).

> **Versão 0.1:** modelo de dados completo, cadastro de **contas** e **categorias** funcionando de ponta a ponta (banco → API → tela). Cartões, faturas e lançamentos chegam na fase 2. Veja o [roadmap](docs/06-roadmap.md).

## Estrutura do repositório

```text
Demain-Financas/
├── docs/               requisitos, regras de negócio, modelo de dados, decisões  ← comece por aqui
├── financas-api/       back-end: Java 25 + Spring Boot 4 + JPA (porta 9000)
├── financas-app/       front-end: Angular 21 (porta 4200)
└── docker-compose.yml  banco MySQL de desenvolvimento
```

## O que instalar

| Ferramenta | Para quê | Como conferir |
| --- | --- | --- |
| [Git](https://git-scm.com/) | clonar e versionar | `git --version` |
| [JDK 25](https://adoptium.net/) | compilar e rodar a API | `java -version` |
| [Maven](https://maven.apache.org/download.cgi) | baixar dependências e rodar a API | `mvn -v` |
| [Node.js](https://nodejs.org/) 20.19+, 22.12+ ou 24+ | rodar o Angular | `node -v` |
| Angular CLI 21 | comando `ng` | `npm install -g @angular/cli@21` |
| [Docker Desktop](https://www.docker.com/products/docker-desktop/) | subir o MySQL sem instalar | `docker -v` |
| [VS Code](https://code.visualstudio.com/) | editor | |

Extensões recomendadas do VS Code: **Extension Pack for Java**, **Spring Boot Extension Pack**, **Angular Language Service**, **REST Client** e **Markdown Preview Mermaid Support**.

> Prefere um MySQL instalado direto na máquina, como no curso? Pode usar: pule o passo 2 e ajuste usuário e senha no `.env` do passo 3.

## Rodando pela primeira vez

**1. Clone o repositório**

```bash
git clone https://github.com/luanafrota600-crypto/Demain-Financas.git
cd Demain-Financas
```

**2. Suba o banco de dados** (com o Docker Desktop aberto)

```bash
docker compose up -d
```

**3. Configure e rode a API**

```bash
cd financas-api
cp .env.example .env        # no Windows (PowerShell): copy .env.example .env
mvn spring-boot:run
```

A API está no ar quando aparecer `Tomcat started on port 9000`. Teste abrindo <http://localhost:9000/conta/consultar> no navegador: deve aparecer uma lista em JSON. Também dá para rodar pelo **Spring Boot Dashboard** do VS Code.

**4. Rode o front-end** (em outro terminal)

```bash
cd financas-app
npm install
ng serve
```

Abra <http://localhost:4200>.

## Testando a API sem o front-end

Abra `financas-api/requisicoes.http` no VS Code (extensão REST Client) e clique em **Send Request** acima de cada exemplo.

## Problemas comuns

| Sintoma | Causa provável |
| --- | --- |
| API não sobe: `Could not resolve placeholder 'DATASOURCE_URL'` | Falta o arquivo `financas-api/.env` (passo 3) |
| API não sobe: `Communications link failure` | O MySQL não está rodando (passo 2) |
| Tela mostra "Não foi possível conectar à API" | A API não está rodando na porta 9000 |
| Erro de CORS no console do navegador (F12) | O front-end está em outra porta: ajuste `CORS_ORIGENS` no `.env` |
| `release version 25 not supported` | O Maven está usando um JDK antigo: instale o JDK 25 e confira `mvn -v` |

## Documentação

| | |
| --- | --- |
| [Visão do produto](docs/01-visao.md) | o problema e o objetivo |
| [Requisitos](docs/02-requisitos.md) | o que o sistema faz, fase por fase |
| [Regras de negócio](docs/03-regras-de-negocio.md) | fatura, parcelamento, saldo, transferências, com exemplos |
| [Modelo de domínio](docs/04-modelo-de-dominio.md) | entidades e diagrama |
| [Decisões](docs/05-decisoes.md) | por que cada escolha foi feita |
| [Roadmap](docs/06-roadmap.md) | próximos passos |
