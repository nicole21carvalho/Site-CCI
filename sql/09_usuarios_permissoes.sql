USE sistema_financas;

-- OBS: execute como usuário administrador (root) para criar usuários e grants
CREATE USER IF NOT EXISTS 'admin_sistema'@'%' IDENTIFIED BY 'Admin123!';
GRANT ALL PRIVILEGES ON sistema_financas.* TO 'admin_sistema'@'%';

CREATE USER IF NOT EXISTS 'usuario_comum'@'%' IDENTIFIED BY 'User123!';
GRANT SELECT, INSERT, UPDATE ON sistema_financas.* TO 'usuario_comum'@'%';

FLUSH PRIVILEGES;
