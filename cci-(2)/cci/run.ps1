# Script para rodar o projeto Spring Boot
Write-Host "Iniciando Spring Boot..." -ForegroundColor Green
& ".\apache-maven-3.9.6\bin\mvn.cmd" spring-boot:run -DskipTests
