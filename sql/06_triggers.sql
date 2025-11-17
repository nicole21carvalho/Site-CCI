USE sistema_financas;

DELIMITER $$

-- Valida valor_total (não pode ser negativo)
CREATE TRIGGER trg_valor_total_venda
BEFORE INSERT ON Venda
FOR EACH ROW
BEGIN
    IF NEW.valor_total < 0 THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Valor total não pode ser negativo';
    END IF;
END$$

-- Preenche data_emissao se não passada
CREATE TRIGGER trg_data_comprovante
BEFORE INSERT ON Comprovante
FOR EACH ROW
BEGIN
    IF NEW.data_emissao IS NULL THEN
        SET NEW.data_emissao = CURDATE();
    END IF;
END$$

DELIMITER ;
