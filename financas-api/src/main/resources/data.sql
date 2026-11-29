-- ==============================================================================
-- Dados iniciais
-- ------------------------------------------------------------------------------
-- Executado automaticamente pelo Spring Boot depois que o Hibernate cria as
-- tabelas (ver spring.sql.init.* no application.properties).
--
-- Cada INSERT tem um ID fixo e fica em uma linha separada. Na primeira execução,
-- os registros são criados. Nas seguintes, cada INSERT falha por ID duplicado e
-- o Spring simplesmente segue em frente (continue-on-error=true). Assim, os dados
-- que você alterar NÃO são sobrescritos ao reiniciar a API.
--
-- As categorias vêm da sua planilha antiga, com os nomes revisados.
-- Fique à vontade para editar, desativar ou criar novas pelo sistema.
-- ==============================================================================

-- ------------------------------------------------------------------------------
-- Contas (saldo inicial zero: ajuste pelo sistema)
-- ------------------------------------------------------------------------------
INSERT INTO conta (id, nome, tipo, saldo_inicial, ativa) VALUES (1, 'Nubank', 'CORRENTE', 0.00, true);
INSERT INTO conta (id, nome, tipo, saldo_inicial, ativa) VALUES (2, 'PicPay', 'CORRENTE', 0.00, true);
INSERT INTO conta (id, nome, tipo, saldo_inicial, ativa) VALUES (3, 'Carteira', 'CARTEIRA', 0.00, true);
INSERT INTO conta (id, nome, tipo, saldo_inicial, ativa) VALUES (4, 'Reserva de emergência', 'POUPANCA', 0.00, true);

-- ------------------------------------------------------------------------------
-- Categorias de receita (bloco "Entradas" da planilha)
-- ------------------------------------------------------------------------------
INSERT INTO categoria (id, nome, grupo, ativa) VALUES (1, 'Salário', 'RECEITA', true);
INSERT INTO categoria (id, nome, grupo, ativa) VALUES (2, 'Renda extra', 'RECEITA', true);
INSERT INTO categoria (id, nome, grupo, ativa) VALUES (3, 'Ajuda da moto', 'RECEITA', true);

-- ------------------------------------------------------------------------------
-- Gastos essenciais
-- Obs.: "Saídas para investimentos" NÃO virou categoria. No sistema, guardar
-- dinheiro é uma transferência para uma conta do tipo POUPANCA/INVESTIMENTO.
-- ------------------------------------------------------------------------------
INSERT INTO categoria (id, nome, grupo, ativa) VALUES (10, 'Internet', 'ESSENCIAL', true);
INSERT INTO categoria (id, nome, grupo, ativa) VALUES (11, 'Moto', 'ESSENCIAL', true);
INSERT INTO categoria (id, nome, grupo, ativa) VALUES (12, 'Rastreador', 'ESSENCIAL', true);
INSERT INTO categoria (id, nome, grupo, ativa) VALUES (13, 'Higiene / Farmácia', 'ESSENCIAL', true);
INSERT INTO categoria (id, nome, grupo, ativa) VALUES (14, 'Guarda-roupa', 'ESSENCIAL', true);
INSERT INTO categoria (id, nome, grupo, ativa) VALUES (15, 'Spotify', 'ESSENCIAL', true);

-- ------------------------------------------------------------------------------
-- Gastos não essenciais
-- ------------------------------------------------------------------------------
INSERT INTO categoria (id, nome, grupo, ativa) VALUES (20, 'Lazer', 'NAO_ESSENCIAL', true);
INSERT INTO categoria (id, nome, grupo, ativa) VALUES (21, 'Alimentação', 'NAO_ESSENCIAL', true);
INSERT INTO categoria (id, nome, grupo, ativa) VALUES (22, 'Streaming', 'NAO_ESSENCIAL', true);
INSERT INTO categoria (id, nome, grupo, ativa) VALUES (23, 'Uber', 'NAO_ESSENCIAL', true);
INSERT INTO categoria (id, nome, grupo, ativa) VALUES (24, 'Compras em lojas', 'NAO_ESSENCIAL', true);
INSERT INTO categoria (id, nome, grupo, ativa) VALUES (25, 'Imprevisto construtivo', 'NAO_ESSENCIAL', true);
INSERT INTO categoria (id, nome, grupo, ativa) VALUES (26, 'Imprevisto que me quebra', 'NAO_ESSENCIAL', true);
