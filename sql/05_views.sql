CREATE VIEW vw_vendas_completas AS
SELECT v.id_venda, c.nome AS cliente, v.data_venda, v.valor_total
FROM Venda v
JOIN Cliente c ON v.id_cliente = c.id_cliente;

CREATE VIEW vw_produtos_insumos AS
SELECT p.nome AS produto, i.nome AS insumo, pi.quantidade
FROM ProdutoInsumo pi
JOIN Produto p ON p.id_produto = pi.id_produto
JOIN Insumo i ON i.id_insumo = pi.id_insumo;
