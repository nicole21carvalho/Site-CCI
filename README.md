# Site-CCI

# Sistema Integrado de Gestão Financeira

Este repositório contém uma aplicação web desenvolvida para a disciplina de Laboratório de Banco de Dados, com foco na integração entre um banco de dados relacional (MySQL) e um banco NoSQL (MongoDB). O sistema foi projetado para demonstrar, de forma prática, conceitos essenciais de modelagem, normalização, regras automatizadas, autenticação e auditoria.

---

##  Objetivo do Projeto

Criar um sistema funcional de gestão financeira capaz de:

- Registrar e organizar informações de empresas, produtos, vendas, clientes, fornecedores e insumos.
- Aplicar recursos avançados de SGBDs (triggers, views, procedures, functions, índices, usuários e permissões).
- Integrar dados estruturados e não estruturados por meio de duas tecnologias de banco de dados complementares.

---

## Arquitetura da Solução

A aplicação foi desenvolvida com uma arquitetura moderna baseada em três camadas:

- **Frontend (React + TypeScript):** interface simples, modular e intuitiva.
- **Backend (Java + Spring Boot):** API responsável pelas regras de negócio, autenticação e comunicação com os bancos.
- **Bancos de Dados:**
  - **MySQL:** armazenamento relacional principal.
  - **MongoDB:** registro de logs e auditoria de operações.

Essa abordagem permite robustez, escalabilidade e clareza no fluxo de informações.

---

##  Tecnologias Utilizadas

### Backend
- Java 17  
- Spring Boot  
- Spring Data JPA  
- Spring Data MongoDB  

### Frontend
- React  
- TypeScript  
- Axios  

### Banco de Dados
- MySQL  
- MongoDB  

---

##  Funcionalidades Principais

- Autenticação de usuários e controle de acesso por grupos.  
- CRUD de entidades principais (empresas, produtos, vendas, clientes, fornecedores, insumos).  
- Registro de vendas com validações automáticas.  
- Emissão de comprovantes.  
- Triggers, views, procedures e functions aplicadas ao MySQL.  
- Geração automática de IDs personalizados.  
- Logs completos no MongoDB para auditoria.

---

## Modelagem do Banco de Dados

O repositório contém:

- **DER (Diagrama Entidade-Relacionamento)**  
- Scripts SQL com criação de tabelas, índices, triggers, views e procedures  
- Estrutura NoSQL para logs no MongoDB  

O DER está disponível na pasta `/docs`.

---

##  Equipe

- Lívia Ferreira Ribeiro Bezerra  
- Maria Clara Ferreira dos Santos  
- Maria Clara Paiva Oliveira Camelo  
- Nicole Reinaldo de Carvalho  
- Pedro Braga de Lima  

Orientação: **Prof. Jeferson Salomão**

---

##  Observação

Este projeto foi desenvolvido exclusivamente para fins acadêmicos como atividade final da disciplina de Laboratório de Banco de Dados.

