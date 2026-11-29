# Modelo de domínio

Este modelo nasceu da análise da planilha antiga. Cada bloco da planilha virou uma entidade (ou uma consulta), e os problemas que ela tinha (ligações por texto, parcelas digitadas à mão, crédito misturado com débito) foram resolvidos na estrutura.

## Da planilha para o sistema

| Na planilha | No sistema |
| --- | --- |
| Aba CATEGORIAS (grupos Entradas, Essenciais, Não essenciais) | `Categoria` + enum `GrupoCategoria` |
| Formas de pagamento à vista (Pix, Dinheiro, Boleto, Débito) | enum `FormaPagamento` |
| Cartões que você usa | `Cartao` |
| "Movimentações do mês" (as 12 abas viram uma tabela com data) | `Lancamento` |
| Campo "Nº parcelas" + "Valor meses anteriores" digitado à mão | `Parcela` ligada a `Fatura`, gerada automaticamente |
| Controle da fatura dos cartões | `Fatura` |
| Colunas "Estimado" × "Real" | `Orcamento` (estimado). O real é calculado. |
| "Dívidas para pagar este mês" | `Lancamento` com status `PREVISTO` |
| "Caixinha da contribuição" e "Saídas para investimentos" | `Conta` do tipo reserva/investimento + `Transferencia` |
| Aba RELATÓRIO | Consultas agregadas da API (não é tabela) |

## Diagrama

```mermaid
erDiagram
    CONTA ||--o{ LANCAMENTO : "paga (pix, débito...)"
    CONTA ||--o{ CARTAO : "paga a fatura de"
    CONTA ||--o{ TRANSFERENCIA : "origem"
    CONTA |o--o{ TRANSFERENCIA : "destino"
    CATEGORIA ||--o{ LANCAMENTO : "classifica"
    CATEGORIA ||--o{ ORCAMENTO : "planejada em"
    CATEGORIA ||--o{ RECORRENCIA : "classifica"
    CARTAO ||--o{ LANCAMENTO : "compra no crédito"
    CARTAO ||--o{ FATURA : "gera"
    LANCAMENTO ||--|{ PARCELA : "dividida em"
    FATURA ||--o{ PARCELA : "cobra"
    FATURA |o--o{ TRANSFERENCIA : "paga por"
    RECORRENCIA |o--o{ LANCAMENTO : "gera"

    CONTA {
        Long id PK
        String nome UK
        TipoConta tipo
        BigDecimal saldoInicial
        boolean ativa
    }
    CATEGORIA {
        Long id PK
        String nome UK
        GrupoCategoria grupo
        boolean ativa
    }
    CARTAO {
        Long id PK
        String nome UK
        BigDecimal limite
        int diaFechamento
        int diaVencimento
        Long contaPagamento_id FK
        boolean ativo
    }
    FATURA {
        Long id PK
        Long cartao_id FK
        int ano
        int mes
        LocalDate dataFechamento
        LocalDate dataVencimento
        StatusFatura status
    }
    LANCAMENTO {
        Long id PK
        TipoLancamento tipo
        String descricao
        LocalDate data
        BigDecimal valorTotal
        FormaPagamento formaPagamento
        int quantidadeParcelas
        StatusLancamento status
        Long categoria_id FK
        Long conta_id FK "nulo se crédito"
        Long cartao_id FK "nulo se não crédito"
        Long recorrencia_id FK "opcional"
    }
    PARCELA {
        Long id PK
        Long lancamento_id FK
        Long fatura_id FK
        int numero
        BigDecimal valor
    }
    TRANSFERENCIA {
        Long id PK
        LocalDate data
        BigDecimal valor
        String descricao
        Long contaOrigem_id FK
        Long contaDestino_id FK "nulo se pagamento de fatura"
        Long fatura_id FK "nulo se entre contas"
    }
    RECORRENCIA {
        Long id PK
        String descricao
        TipoLancamento tipo
        BigDecimal valor
        FormaPagamento formaPagamento
        Frequencia frequencia
        int diaVencimento
        LocalDate dataInicio
        LocalDate dataFim "opcional"
        boolean ativa
    }
    ORCAMENTO {
        Long id PK
        Long categoria_id FK
        int ano
        int mes
        BigDecimal valorPlanejado
    }
```

## Enums

| Enum | Valores |
| --- | --- |
| `TipoConta` | `CORRENTE`, `CARTEIRA`, `POUPANCA`, `INVESTIMENTO` |
| `GrupoCategoria` | `RECEITA`, `ESSENCIAL`, `NAO_ESSENCIAL` |
| `TipoLancamento` | `RECEITA`, `DESPESA` |
| `FormaPagamento` | `PIX`, `DINHEIRO`, `DEBITO`, `BOLETO`, `CREDITO` |
| `StatusLancamento` | `PREVISTO`, `EFETIVADO`, `CANCELADO` |
| `StatusFatura` | `ABERTA`, `FECHADA`, `PAGA` |
| `Frequencia` | `SEMANAL`, `MENSAL`, `ANUAL` |

## Restrições de unicidade

| Entidade | Restrição | Por quê |
| --- | --- | --- |
| `Conta` | `nome` | evitar duas contas "Nubank" |
| `Categoria` | `nome` | RN01 |
| `Cartao` | `nome` | evitar cartões duplicados |
| `Fatura` | `cartao + ano + mes` | um cartão tem só uma fatura por mês |
| `Parcela` | `lancamento + numero` | não repetir a parcela 2 de uma compra |
| `Orcamento` | `categoria + ano + mes` | RN15 |

## Situação atual (versão 0.1)

Todas as entidades acima **já existem no código** e as tabelas são criadas pelo Hibernate. Mas só **Conta** e **Categoria** têm Repository, Service, Controller e telas. As demais entidades ganham suas camadas nas próximas fases (ver [roadmap](06-roadmap.md)).
