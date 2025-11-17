USE sistema_financas;

DELIMITER $$
CREATE FUNCTION gen_id()
RETURNS VARCHAR(36)
DETERMINISTIC
BEGIN
    -- Gera um UUID; formato padrão, suficiente para identificar registros
    RETURN UUID();
END $$
DELIMITER ;
