# Regras de negócio

Cada regra tem um número (RNxx), uma descrição e **exemplos concretos**. Os exemplos são escritos de propósito no formato *dado / quando / então*, porque na fase de testes cada um deles vira um teste automatizado.

O princípio que guia todas as regras:

> **O mesmo dinheiro nunca é contado duas vezes.**
> Uma despesa muda o seu patrimônio. Uma transferência apenas muda o dinheiro de lugar. Uma compra no crédito cria uma obrigação, que só tira dinheiro da conta quando a fatura é paga.

---

## Contas e categorias (fase 1)

### RN01 — Nome de categoria único

Não podem existir duas categorias com o mesmo nome.

- **Dado** que existe a categoria "Alimentação", **quando** eu tento cadastrar outra "Alimentação", **então** o cadastro é recusado.

### RN02 — Exclusão lógica

Contas e categorias não são apagadas do banco. "Remover" significa marcar como **inativa**. Registros inativos não aparecem para novos lançamentos, mas continuam ligados aos lançamentos antigos.

- **Dado** que a categoria "Spotify" tem lançamentos em março, **quando** eu a removo em junho, **então** ela fica inativa e os lançamentos de março continuam mostrando "Spotify".

### RN03 — Saldo da conta

O saldo atual de uma conta é:

```text
saldo atual = saldo inicial
            + receitas efetivadas na conta
            − despesas efetivadas na conta (pix, débito, dinheiro, boleto)
            + transferências recebidas
            − transferências enviadas (inclui pagamentos de fatura)
```

Compras no **crédito não entram** nessa conta: elas só afetam o saldo quando a fatura é paga (RN09).

- **Dado** uma conta com saldo inicial de R$ 1.000, **quando** recebo R$ 2.500 de salário, pago R$ 50 no débito e faço uma compra de R$ 200 no crédito, **então** o saldo é R$ 3.450.

---

## Lançamentos (fase 2)

### RN04 — Forma de pagamento define o destino

Todo lançamento tem uma forma de pagamento: `PIX`, `DINHEIRO`, `DEBITO`, `BOLETO` ou `CREDITO`.

- Se a forma for **`CREDITO`**, o lançamento é ligado a um **cartão** e **não** a uma conta.
- Para **qualquer outra forma**, o lançamento é ligado a uma **conta** e **não** a um cartão.
- Um lançamento **nunca** tem conta e cartão ao mesmo tempo.

### RN05 — Receitas entram em conta

Uma receita (salário, renda extra) é sempre ligada a uma conta. Estornos no cartão são tratados pela RN13.

### RN06 — Status do lançamento

| Status | Significado | Conta no saldo e nos relatórios "real"? |
| --- | --- | --- |
| `PREVISTO` | Ainda vai acontecer (conta a pagar, recorrência) | Não, só no "planejado" |
| `EFETIVADO` | Aconteceu | Sim |
| `CANCELADO` | Foi desfeito (exclusão lógica) | Não |

---

## Cartões e faturas (fase 2)

### RN07 — Em qual fatura a compra cai

Cada cartão tem um **dia de fechamento** (F) e um **dia de vencimento** (V).

1. Se o dia da compra é **menor que F**, a compra entra na fatura que **fecha neste mês**.
2. Se o dia da compra é **igual ou maior que F**, ela entra na fatura que **fecha no mês seguinte**.
3. A fatura **vence** no dia V: no mesmo mês do fechamento se V > F, ou no mês seguinte se V ≤ F.
4. A fatura é identificada pelo **mês do vencimento** (como os bancos fazem: "fatura de março").
5. Se o mês não tem o dia (por exemplo, fechamento dia 31 em fevereiro), usa-se o **último dia do mês**.

**Exemplos** com um cartão de fechamento no dia **3** e vencimento no dia **10**:

| Data da compra | Fecha em | Vence em | Fatura |
| --- | --- | --- | --- |
| 20/01 | 03/02 | 10/02 | fevereiro |
| 02/02 | 03/02 | 10/02 | fevereiro |
| 03/02 | 03/03 | 10/03 | março |

**Exemplo** com fechamento no dia **25** e vencimento no dia **5**:

| Data da compra | Fecha em | Vence em | Fatura |
| --- | --- | --- | --- |
| 10/01 | 25/01 | 05/02 | fevereiro |

### RN08 — Parcelamento

Uma compra parcelada é registrada **uma única vez** (o lançamento original, com o valor total) e gera **N parcelas**:

1. A parcela 1 cai na fatura calculada pela RN07. Cada parcela seguinte cai na fatura do mês seguinte.
2. O valor de cada parcela é o total dividido por N, **arredondado para baixo em centavos**. A **última parcela** recebe a diferença.
3. A soma das parcelas é **sempre igual** ao valor total.
4. O número de parcelas vai de **1 a 36**. Uma compra à vista no crédito tem 1 parcela.

- **Dado** uma compra de R$ 600 em 6x, **então** são geradas 6 parcelas de R$ 100.
- **Dado** uma compra de R$ 100 em 3x, **então** as parcelas são R$ 33,33 + R$ 33,33 + R$ 33,34.

### RN09 — Pagamento de fatura é transferência, não despesa

Pagar uma fatura gera uma **transferência** da conta pagadora para a fatura. Ela diminui o saldo da conta (RN03), mas **não** aparece como despesa, porque as compras já foram contadas.

- **Dado** compras de R$ 200 no crédito em janeiro, **quando** pago a fatura de R$ 200 em fevereiro, **então** o total de despesas continua R$ 200 (e não R$ 400) e a conta diminui R$ 200.

### RN10 — Em que mês a despesa no crédito conta

Para orçamento e relatórios mensais, uma despesa no crédito conta no **mês da fatura** de cada parcela, e não no mês da compra. A compra original continua no histórico com a data em que foi feita.

- **Dado** uma TV de R$ 600 em 6x comprada em 20/01 (cartão que fecha dia 3), **então** o relatório mostra R$ 100 de fevereiro a julho.

### RN11 — Limite disponível

```text
limite disponível = limite do cartão − soma das parcelas em faturas ainda não pagas
```

### RN12 — Status da fatura

`ABERTA` (ainda recebe compras) → `FECHADA` (passou do fechamento, aguardando pagamento) → `PAGA`.

---

## Regras planejadas (fases 3 e seguintes)

| Regra | Resumo |
| --- | --- |
| RN13 — Estorno | Um estorno é ligado à compra original e abate o valor na fatura, sem apagar o histórico. |
| RN14 — Recorrência | Uma recorrência (assinatura, internet) gera um lançamento **previsto** a cada ciclo, até a data final (se houver). É diferente de parcelamento, que tem número fixo de parcelas. |
| RN15 — Orçamento único | Só existe um orçamento por categoria em cada mês. |
| RN16 — Transferência válida | Conta de origem e de destino precisam ser diferentes, e o valor precisa ser maior que zero. |
| RN17 — Importação com IA | Nada sugerido pela IA é salvo sem confirmação do usuário. As sugestões ficam como "pendentes de revisão". |
