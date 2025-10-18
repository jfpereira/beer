# 🍺 Beer Management App

## 📖 Descrição

A **Beer Management App** é uma aplicação full-stack desenvolvida em **Java 21 (Spring Boot)** e **Angular**, com base de dados **MySQL**, que permite gerir uma lista de cervejas — criar, consultar, eliminar e listar todas as existentes.

O objetivo principal é demonstrar uma arquitetura simples mas completa, com separação clara entre **frontend**, **backend** e **base de dados**.

---

## 🧱 Arquitetura da Aplicação

A aplicação está dividida em três camadas principais:

1. **Frontend (Angular)**
    - Responsável pela interface de utilizador.
    - Comunica com o backend através de chamadas REST (`http://localhost:8080/beer`).

2. **Backend (Java 21 + Spring Boot)**
    - Expõe a API REST.
    - Implementa toda a lógica de negócio.
    - Utiliza o `BeerRepository` para interagir com a base de dados.

3. **Base de Dados (MySQL)**
    - Armazena a informação das cervejas (id, nome, tipo, dataCriação, dataUltimaModificação).

---

## ⚙️ Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3.x**
- **Spring Web / Data JPA**
- **Lombok**
- **MySQL 8+**
- **Angular (v15+ recomendado)**
- **Node.js / npm**
- **Maven**

---

## 🗄️ Estrutura da Base de Dados

Cria uma base de dados MySQL chamada `beer_db` e uma tabela `beer` com a seguinte estrutura:

```sql
CREATE DATABASE beer_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE beer_db;

CREATE TABLE beer (
    id_beer INT AUTO_INCREMENT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NULL DEFAULT NULL,
    type VARCHAR(100) NULL DEFAULT NULL,
    CREATED_AT TIMESTAMP NULL DEFAULT NULL,
	UPDATED_AT TIMESTAMP NULL DEFAULT NULL,
	PRIMARY KEY (ID_BEER) USING BTREE
);
