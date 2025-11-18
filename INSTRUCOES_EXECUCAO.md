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

### Opção 2: Desenvolvimento separado (Frontend + Backend)

**Terminal 1 - Backend:**
```powershell
cd "C:\Users\pedroblima\Desktop\novo\Site-CCI\cci-(2)\cci"
.\.mvn\apache-maven-3.9.6\bin\mvn.cmd spring-boot:run -DskipTests
```

**Terminal 2 - Frontend:**
```powershell
cd "C:\Users\pedroblima\Desktop\novo\Site-CCI\Front-end-PBDL"
npm run dev
```

Acesse:
- Frontend: http://localhost:3000
- Backend API: http://localhost:8080/api

## 🔧 Comandos Úteis

### Compilar o projeto
```powershell
.\.mvn\apache-maven-3.9.6\bin\mvn.cmd clean compile
```

### Gerar novo build do frontend
```powershell
cd "C:\Users\pedroblima\Desktop\novo\Site-CCI\Front-end-PBDL"
npm run build:fast
```

### Copiar build atualizado para o backend
```powershell
Copy-Item -Path "C:\Users\pedroblima\Desktop\novo\Site-CCI\Front-end-PBDL\dist\*" -Destination "C:\Users\pedroblima\Desktop\novo\Site-CCI\cci-(2)\cci\src\main\resources\static" -Recurse -Force
```

## ⚠️ Solução de Problemas

### Erro: Porta 8080 já em uso
Altere a porta no `application.properties`:
```properties
server.port=8081
```

### Erro: Banco de dados não conecta
Verifique se MySQL e MongoDB estão rodando:
```powershell
# MySQL
mysql -u app_user -p

# MongoDB
mongosh
```

### Erro: Maven não encontrado
Use o caminho completo:
```powershell
.\.mvn\apache-maven-3.9.6\bin\mvn.cmd -v
```

## 📁 Estrutura do Projeto
```
Site-CCI/
├── cci-(2)/cci/              # Backend Spring Boot
│   ├── src/main/
│   │   ├── java/br/com/cci/  # Código Java
│   │   └── resources/
│   │       ├── static/        # Frontend build (React)
│   │       └── application.properties
│   ├── pom.xml               # Dependências Maven
│   └── .mvn/                 # Maven local
├── Front-end-PBDL/           # Frontend React (desenvolvimento)
│   ├── src/
│   ├── dist/                 # Build do frontend
│   └── package.json
└── sql/                      # Scripts SQL
```

## ✨ O Que Foi Integrado
1. ✅ Frontend React buildado e servido pelo Spring Boot
2. ✅ Backend configurado para aceitar CORS do frontend
3. ✅ Dependências do Maven limpas e sem duplicatas
4. ✅ Estrutura de pacotes ajustada para padrão Maven (`src/main/java`)
5. ✅ Encoding do `application.properties` corrigido (UTF-8)
6. ✅ Maven Wrapper configurado para download automático

## 🎓 Entrega do Trabalho
Para demonstrar o projeto funcionando:
1. Certifique-se de que MySQL e MongoDB estão rodando
2. Execute o comando da **Opção 1**
3. Abra o navegador em http://localhost:8080
4. Mostre a integração: frontend servido pelo backend + APIs funcionando

---

**Projeto pronto para execução! 🎉**
