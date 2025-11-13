# 🧑‍💻 CRUD de Usuários - Spring Boot

Este projeto é uma API REST para gerenciamento de usuários, construída com **Spring Boot**. Ela permite criar, listar, atualizar e deletar usuários. A documentação da API é gerada automaticamente com **Swagger**.

## 🚀 Tecnologias utilizadas

- Java 17+
- Spring Boot
- Spring Data JPA
- H2 Database (ou outro banco relacional)
- Swagger (Springdoc OpenAPI)
- Maven

## 📦 Endpoints principais

| Método | Endpoint      | Descrição                  |
|--------|---------------|----------------------------|
| GET    | `/users`      | Lista todos os usuários    |
| GET    | `/users/{id}` | Busca usuário por ID       |
| POST   | `/create`     | Cria um novo usuário       |
| PUT    | `/users/{id}` | Atualiza dados do usuário  |
| DELETE | `/users/{id}` | Remove um usuário          |

## 📘 Documentação da API

Acesse a interface Swagger em: http://localhost:8080/swagger-ui/index.html

