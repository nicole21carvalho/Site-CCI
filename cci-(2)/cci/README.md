# Como rodar o projeto Site-CCI (backend + frontend + banco) em uma porta

## Pré-requisitos
- Java 17 ou superior instalado (já detectado Java 25)
- Maven já extraído em `.mvn/apache-maven-3.9.6` (não precisa instalar globalmente)
- Banco de dados MySQL e MongoDB rodando localmente (ajuste usuário/senha se necessário)
- Frontend já buildado e copiado para `src/main/resources/static` (feito)

## Passo a passo para rodar tudo

### 1. Inicie o banco de dados
- MySQL: crie o banco `cci_db` e usuário conforme `application.properties`
- MongoDB: crie o banco `CCI_database` se necessário

### 2. Execute o backend (Spring Boot) que serve o frontend
Abra o PowerShell e execute:

```powershell
cd "C:\Users\pedroblima\Desktop\novo\Site-CCI\cci (2)\cci"
..\.mvn\apache-maven-3.9.6\bin\mvn.cmd -DskipTests spring-boot:run
```

- O backend irá subir na porta 8080 (padrão Spring Boot)
- O frontend será servido automaticamente em `http://localhost:8080`
- As APIs estarão disponíveis em `/api/...`

### 3. Acesse o sistema
Abra o navegador e acesse:
```
http://localhost:8080
```

### 4. Possíveis problemas e soluções
- Se aparecer erro de banco, verifique se o MySQL/MongoDB estão rodando e se o usuário/senha estão corretos em `src/main/resources/application.properties`
- Se aparecer erro de porta ocupada, mate o processo que está usando a porta 8080 ou altere a porta no `application.properties`:
  ```
  server.port=8081
  ```
- Se precisar rodar o Maven manualmente, use:
  ```powershell
  .mvn\apache-maven-3.9.6\bin\mvn.cmd -v
  ```

### 5. Estrutura do projeto
- Backend: `cci (2)/cci` (Java Spring Boot)
- Frontend: `Front-end-PBDL` (React, já buildado)
- Banco: MySQL/MongoDB

---

Se seguir este passo a passo, o sistema estará rodando em uma porta só, com backend, frontend e banco integrados.
Se precisar de mais ajuda, envie o erro exato que aparece no terminal.
