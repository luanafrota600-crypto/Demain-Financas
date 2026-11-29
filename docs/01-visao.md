# Visão do produto

## O problema

O controle financeiro pessoal era feito em uma planilha do Excel com 12 abas mensais. Ela funcionava, mas:

- **Lançar cada gasto era trabalhoso**, principalmente pelo celular, e o uso acabou ficando esporádico.
- **Compras parceladas não iam para os meses seguintes**: o valor das faturas anteriores precisava ser digitado à mão.
- **Tudo era ligado pelo nome do texto**: renomear uma categoria quebrava os totais.
- **Crédito, débito e pagamento de fatura se misturavam**, o que facilita contar o mesmo dinheiro duas vezes.
- **Guardar dinheiro (reserva, investimentos) aparecia como gasto**, quando na verdade o dinheiro continua sendo seu.

## O objetivo

Construir um sistema web, acessível pelo computador e pelo celular, que responda com clareza:

1. **Quanto entrou e quanto saiu** no mês?
2. **Quanto ainda posso gastar** em cada categoria, comparando o planejado com o real?
3. **Quanto já está comprometido nos cartões**, inclusive nas parcelas dos próximos meses?
4. **Quanto tenho em cada conta** (corrente, carteira, reserva)?

## Para quem é

Uso pessoal, de um único usuário. O sistema nasce preparado para autenticação porque lida com dados financeiros e vai ser publicado na internet.

## Objetivo de aprendizado

Este projeto também é um laboratório da especialização. Ele segue a mesma arquitetura e o mesmo estilo do projeto de exemplo do curso (SGCM), aplicando os conteúdos de:

- **Frameworks Back-end:** Spring Boot, JPA/Hibernate, API REST em camadas, CORS
- **Frameworks Front-end:** Angular, componentes, signals, rotas, HttpClient, interceptadores
- **Programação Avançada Back-end:** DTOs, validação, paginação, Liquibase, Swagger, Spring Security com JWT, integração com APIs externas

## Fora do escopo (por enquanto)

- Integração direta com bancos (Open Finance)
- Vários usuários compartilhando as mesmas finanças
- Aplicativo nativo Android/iOS (o acesso pelo celular será via PWA)
