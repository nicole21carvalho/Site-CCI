# Site-CCI

# Sistema Integrado de Gestão Financeira

Este repositório contém uma aplicação web desenvolvida para a disciplina de Laboratório de Banco de Dados. O projeto integra um banco de dados relacional (MySQL) e um banco NoSQL (MongoDB) com uma arquitetura moderna baseada em backend Java Spring Boot e frontend React.

O sistema foi desenvolvido com foco em demonstrar, de forma prática, conceitos essenciais de bancos de dados, regras de negócio e integração entre tecnologias.

---

## 🎯 Objetivo do Projeto

Criar um sistema funcional de gestão financeira capaz de:

- Registrar e organizar informações de empresas, produtos, clientes, fornecedores, insumos e vendas.
- Aplicar recursos avançados de SGBDs, como triggers, views, procedures, functions, índices e controle de acesso.
- Utilizar simultaneamente bancos relacionais e não relacionais.
- Registrar logs e operações críticas no MongoDB, garantindo auditoria e rastreabilidade.

---

## 🏛 Arquitetura da Solução

A aplicação é baseada em três camadas:

- **Frontend (React + TypeScript):** interface simples, modular e intuitiva.  
- **Backend (Spring Boot):** API responsável pelas regras de negócio, autenticação e integração com os bancos.
- **Bancos de Dados:**
  - **MySQL:** armazenamento principal e modelagem relacional.
  - **MongoDB:** registro de logs e eventos do sistema.

Essa estrutura garante organização, segurança e bom desempenho do fluxo de informações.

---

## 🔧 Tecnologias Utilizadas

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

## 📌 Funcionalidades Principais

- Autenticação de usuários  
- Controle de acesso baseado em grupos  
- CRUD completo das entidades principais  
- Registro e validação de vendas  
- Emissão de comprovantes  
- Triggers, views, procedures e functions aplicadas ao MySQL  
- Geração personalizada de IDs  
- Logs detalhados no MongoDB  

---

## 🗂 Modelagem do Banco de Dados

O repositório inclui:

- Diagrama Entidade-Relacionamento (DER)  
- Scripts de criação e povoamento das tabelas  
- Triggers, views, procedures e functions  
- Estrutura de logs no MongoDB  

O DER está localizado na pasta `/docs`.

---

## 👥 Equipe

- Lívia Ferreira Ribeiro Bezerra  
- Maria Clara Ferreira dos Santos  
- Maria Clara Paiva Oliveira Camelo  
- Nicole Reinaldo de Carvalho  
- Pedro Braga de Lima  

Orientação: **Prof. Jeferson Salomão**

---

## 📄 Observação

Este projeto foi desenvolvido exclusivamente para fins acadêmicos como atividade final da disciplina de Laboratório de Banco de Dados.

