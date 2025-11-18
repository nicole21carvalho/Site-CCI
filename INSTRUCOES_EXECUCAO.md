# 🚀 Instruções para Executar o Projeto Site-CCI

## ✅ Status do Projeto
- ✅ Backend (Spring Boot) e Frontend (React) integrados
- ✅ Build do frontend copiado para `src/main/resources/static`
- ✅ Dependências do Maven corrigidas
- ✅ Estrutura de pacotes ajustada para padrão Maven
- ✅ Todos os erros de compilação corrigidos

## 📋 Pré-requisitos
1. **Java 17+** instalado (você já tem Java 25 ✅)
2. **Maven** local extraído em `.mvn/apache-maven-3.9.6` ✅
3. **MySQL** rodando na porta 3306
4. **MongoDB** rodando na porta 27017

## 🗄️ Configuração do Banco de Dados

### MySQL
Crie o banco e usuário conforme configurado em `application.properties`:
```sql
CREATE DATABASE cci_db;
CREATE USER 'app_user'@'localhost' IDENTIFIED BY 'CCI_SenhaSegura123';
GRANT ALL PRIVILEGES ON cci_db.* TO 'app_user'@'localhost';
FLUSH PRIVILEGES;
```

### MongoDB
O MongoDB será conectado automaticamente ao banco `CCI_database` na URI `mongodb://localhost:27017/CCI_database`.

## 🎯 Como Executar

### Opção 1: Rodar tudo em uma porta (RECOMENDADO)
Execute o comando abaixo na pasta do backend:

```powershell
cd "C:\Users\pedroblima\Desktop\novo\Site-CCI\cci-(2)\cci"
.\.mvn\apache-maven-3.9.6\bin\mvn.cmd clean spring-boot:run -DskipTests
```

Acesse: **http://localhost:8080**
- O frontend React será servido automaticamente
- As APIs estarão disponíveis em `/api/...`


3. Abra o navegador em http://localhost:8080
4. Mostre a integração: frontend servido pelo backend + APIs funcionando

---

**Projeto pronto para execução! 🎉**
