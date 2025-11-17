-- 04_indices.sql (seguro: cria índices somente se não existirem)
USE sistema_financas;

-- Cliente: idx_cliente_tipo
SELECT COUNT(*) INTO @cnt
FROM INFORMATION_SCHEMA.STATISTICS
WHERE TABLE_SCHEMA = 'sistema_financas' AND TABLE_NAME = 'Cliente' AND INDEX_NAME = 'idx_cliente_tipo';
SET @sql = IF(@cnt = 0, 'CREATE INDEX idx_cliente_tipo ON Cliente(tipo);', 'SELECT "idx_cliente_tipo already exists"');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- Produto: idx_produto_nome
SELECT COUNT(*) INTO @cnt
FROM INFORMATION_SCHEMA.STATISTICS
WHERE TABLE_SCHEMA = 'sistema_financas' AND TABLE_NAME = 'Produto' AND INDEX_NAME = 'idx_produto_nome';
SET @sql = IF(@cnt = 0, 'CREATE INDEX idx_produto_nome ON Produto(nome);', 'SELECT "idx_produto_nome already exists"');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- Insumo: idx_insumo_nome
SELECT COUNT(*) INTO @cnt
FROM INFORMATION_SCHEMA.STATISTICS
WHERE TABLE_SCHEMA = 'sistema_financas' AND TABLE_NAME = 'Insumo' AND INDEX_NAME = 'idx_insumo_nome';
SET @sql = IF(@cnt = 0, 'CREATE INDEX idx_insumo_nome ON Insumo(nome);', 'SELECT "idx_insumo_nome already exists"');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- Venda: idx_venda_data
SELECT COUNT(*) INTO @cnt
FROM INFORMATION_SCHEMA.STATISTICS
WHERE TABLE_SCHEMA = 'sistema_financas' AND TABLE_NAME = 'Venda' AND INDEX_NAME = 'idx_venda_data';
SET @sql = IF(@cnt = 0, 'CREATE INDEX idx_venda_data ON Venda(data_venda);', 'SELECT "idx_venda_data already exists"');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;
