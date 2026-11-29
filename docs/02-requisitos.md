# Requisitos

Os requisitos funcionais estão escritos como **histórias de usuário**: *como [quem], quero [o quê], para [por quê]*. A coluna **Fase** indica em qual etapa do [roadmap](06-roadmap.md) ele será implementado.

## Requisitos funcionais

### Cadastros básicos

| ID | História | Fase |
| --- | --- | --- |
| RF01 | Como usuário, quero cadastrar minhas **contas** (corrente, carteira, poupança, investimento) com um saldo inicial, para saber quanto tenho em cada lugar. | 1 ✅ |
| RF02 | Como usuário, quero cadastrar **categorias** agrupadas em receita, gasto essencial e gasto não essencial, para organizar meus lançamentos. | 1 ✅ |
| RF03 | Como usuário, quero **desativar** uma conta ou categoria sem apagá-la, para não perder o histórico dos lançamentos antigos. | 1 ✅ |
| RF04 | Como usuário, quero **buscar** contas e categorias pelo nome, para encontrá-las rapidamente. | 1 ✅ |

### Cartões de crédito

| ID | História | Fase |
| --- | --- | --- |
| RF05 | Como usuário, quero cadastrar meus **cartões** com limite, dia de fechamento, dia de vencimento e a conta que paga a fatura. | 2 |
| RF06 | Como usuário, quero que cada compra no crédito entre **automaticamente na fatura certa**, de acordo com o dia de fechamento. | 2 |
| RF07 | Como usuário, quero lançar uma **compra parcelada** uma única vez e ver as parcelas distribuídas nas faturas seguintes. | 2 |
| RF08 | Como usuário, quero **pagar uma fatura** e ver o valor sair da conta escolhida, sem que isso conte como um novo gasto. | 2 |
| RF09 | Como usuário, quero ver o **limite disponível** de cada cartão. | 2 |

### Lançamentos e transferências

| ID | História | Fase |
| --- | --- | --- |
| RF10 | Como usuário, quero registrar **receitas e despesas** com data, categoria, descrição, valor e forma de pagamento. | 2 |
| RF11 | Como usuário, quero registrar **transferências** entre minhas contas (por exemplo, guardar dinheiro na reserva), sem que elas contem como gasto. | 2 |
| RF12 | Como usuário, quero registrar **contas a pagar** (lançamentos previstos) e marcá-las como pagas depois. | 3 |
| RF13 | Como usuário, quero cadastrar **cobranças recorrentes** (assinaturas, internet, aluguel) que geram lançamentos previstos todo mês. | 3 |
| RF14 | Como usuário, quero **cancelar** um lançamento sem apagá-lo do histórico. | 2 |

### Planejamento e relatórios

| ID | História | Fase |
| --- | --- | --- |
| RF15 | Como usuário, quero definir um **orçamento** (valor estimado) por categoria em cada mês. | 3 |
| RF16 | Como usuário, quero ver o **resumo do mês**: entradas, saídas e saldo, planejado × real. | 3 |
| RF17 | Como usuário, quero ver o **relatório anual** por mês e por categoria. | 3 |

### Inteligência artificial

| ID | História | Fase |
| --- | --- | --- |
| RF18 | Como usuário, quero escrever um gasto em linguagem natural ("gastei 35 no lanche hoje no pix") e receber um lançamento **sugerido para confirmar**. | 5 |
| RF19 | Como usuário, quero importar o **extrato** do banco (CSV/OFX) e revisar os lançamentos antes de salvar. | 5 |

## Requisitos não funcionais

| ID | Requisito |
| --- | --- |
| RNF01 | A interface deve ser **responsiva** e utilizável no celular. |
| RNF02 | Valores monetários devem usar **`BigDecimal`** no back-end, nunca `double` ou `float`. |
| RNF03 | Credenciais (banco, chaves de API) **nunca** são versionadas: ficam em variáveis de ambiente / arquivo `.env`. |
| RNF04 | Nenhum registro financeiro é apagado fisicamente: a exclusão é **lógica** (status ou campo `ativo`). |
| RNF05 | Antes de ser publicada, a API deve exigir **autenticação** (fase 4). |
| RNF06 | A hospedagem deve ter **custo zero** ou próximo disso. |
| RNF07 | O código segue o padrão do curso: **português**, pacotes por funcionalidade, camadas Controller → Service → Repository. |
