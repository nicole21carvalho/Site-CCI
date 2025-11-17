USE sistema_financas;

-- Empresa
INSERT INTO Empresa (id_empresa, nome, cnpj, telefone, endereco)
VALUES (gen_id(), 'Centro de Convivência Idosos', '12345678000100', '6130000000', 'Brasília');

-- Fornecedor
INSERT INTO Fornecedor (id_fornecedor, nome, cnpj, telefone, endereco)
VALUES (gen_id(), 'Casa dos Insumos', '87654321000100', '6133333333', 'Taguatinga');

-- Insumo
INSERT INTO Insumo (id_insumo, nome, descricao, unidade)
VALUES (gen_id(), 'Linha de crochê', 'Fio 100% algodão', 'un');

-- Produto
INSERT INTO Produto (id_produto, nome, descricao, preco)
VALUES (gen_id(), 'Centro de Mesa de Crochê', 'Peça artesanal feita à mão', 75.00);

-- Cliente (pessoa física)
INSERT INTO Cliente (id_cliente, tipo, nome, cpf, telefone, endereco)
VALUES (gen_id(), 'FISICA', 'João da Silva', '12345678901', '61999999999', 'Asa Norte');

-- Exemplo de Venda vinculada ao cliente acima
INSERT INTO Venda (id_venda, id_cliente, data_venda, valor_total)
VALUES (gen_id(), (SELECT id_cliente FROM Cliente LIMIT 1), CURDATE(), 75.00);

-- Exemplo de Comprovante para a venda
INSERT INTO Comprovante (id_comprovante, id_venda, data_emissao)
VALUES (gen_id(), (SELECT id_venda FROM Venda LIMIT 1), CURDATE());

-- ProdutoInsumo: relacionar produto e insumo (ex.: kit precisa de 0.5 unidade de linha)
INSERT INTO ProdutoInsumo (id_produto, id_insumo, quantidade)
VALUES (
  (SELECT id_produto FROM Produto LIMIT 1),
  (SELECT id_insumo FROM Insumo LIMIT 1),
  0.5
);

-- VendaProduto: associar produto à venda
INSERT INTO VendaProduto (id_venda, id_produto, quantidade, preco_unit)
VALUES (
  (SELECT id_venda FROM Venda LIMIT 1),
  (SELECT id_produto FROM Produto LIMIT 1),
  1,
  75.00
);

-- Fornece: associar fornecedor e insumo
INSERT INTO Fornece (id_fornecedor, id_insumo, data_fornecimento, quantidade)
VALUES (
  (SELECT id_fornecedor FROM Fornecedor LIMIT 1),
  (SELECT id_insumo FROM Insumo LIMIT 1),
  CURDATE(),
  100
);
