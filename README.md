# ForumHub API

![Java](https://img.shields.io/badge/Java-17-blue?style=for-the-badge&logo=java)
![Spring](https://img.shields.io/badge/Spring_Boot-3-green?style=for-the-badge&logo=spring)
![MySQL](https://img.shields.io/badge/MySQL-8-blue?style=for-the-badge&logo=mysql)
![JWT](https://img.shields.io/badge/JWT-auth-orange?style=for-the-badge&logo=jsonwebtokens)

API REST para um fórum de discussão, desenvolvida como parte do desafio do programa **Oracle Next Education (ONE) G6** em parceria com a Alura. A aplicação permite que usuários autenticados criem, leiam, atualizem e deletem tópicos de discussão.

## ✨ Funcionalidades

-   **Autenticação e Autorização**: Sistema seguro com JWT (JSON Web Tokens) para proteger os endpoints.
-   **CRUD de Tópicos**: Operações completas para criar, ler, atualizar e deletar tópicos.
-   **Validações**: Regras de negócio e validações de dados de entrada para garantir a integridade das informações.
-   **Endpoints Documentados**: Rotas claras e bem definidas para interagir com a API.
-   **Boas Práticas**: Uso de DTOs (Data Transfer Objects), Services, Repositories e tratamento de exceções.

## 🛠️ Tecnologias Utilizadas

-   **Java 17**
-   **Spring Boot 3**
-   **Spring Security**: Para controle de autenticação e autorização.
-   **JPA / Hibernate**: Para persistência de dados.
-   **MySQL**: Banco de dados relacional.
-   **Maven**: Gerenciador de dependências.
-   **Lombok**: Para reduzir código boilerplate.
-   **Auth0 JWT**: Para geração e validação de tokens JWT.

## ⚙️ Pré-requisitos

Antes de começar, você vai precisar ter instalado em sua máquina:
-   Java JDK 17 ou superior
-   Maven 3.8 ou superior
-   MySQL 8.0 ou um banco de dados compatível (Docker é uma ótima opção).
-   Uma ferramenta para testar APIs, como [Postman](https://www.postman.com/) ou [Insomnia](https://insomnia.rest/).
    
