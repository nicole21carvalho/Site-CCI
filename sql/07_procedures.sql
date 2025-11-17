USE sistema_financas;

DELIMITER $$

-- Registrar venda (usa colunas explícitas)
CREATE PROCEDURE registrar_venda(
    IN p_id_cliente VARCHAR(36),
    IN p_valor DECIMAL(10,2)
)
BEGIN
    INSERT INTO Venda (id_venda, id_cliente, data_venda, valor_total)
    VALUES (gen_id(), p_id_cliente, CURDATE(), p_valor);
END$$

-- Adicionar produto com colunas explícitas
CREATE PROCEDURE adicionar_produto(
    IN p_nome VARCHAR(150),
    IN p_desc TEXT,
    IN p_preco DECIMAL(10,2)
)
BEGIN
    INSERT INTO Produto (id_produto, nome, descricao, preco)
    VALUES (gen_id(), p_nome, p_desc, p_preco);
END$$

DELIMITER ;
