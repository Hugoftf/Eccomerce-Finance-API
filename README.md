# 🛒 Ecommerce Finance API

API REST desenvolvida com **Java + Spring Boot** para simular um sistema completo de **e-commerce integrado a controle financeiro**.

O projeto foi criado com foco em consolidar conhecimentos em desenvolvimento backend, abordando autenticação, modelagem de dados, arquitetura em camadas e boas práticas com o ecossistema Spring.

---

## 🚀 Tecnologias utilizadas

* Java 17+
* Spring Boot
* Spring Data JPA
* Spring Security
* JWT (JSON Web Token)
* PostgreSQL
* Docker
* PgAdmin4
* Maven
* Bean Validation

---

## 📌 Funcionalidades

* Cadastro e gerenciamento de produtos
* Organização por categorias
* Criação e gerenciamento de pedidos (orders)
* Controle de status dos pedidos
* Registro de transações financeiras
* Autenticação e autorização com JWT
* Validação de dados com DTOs
* Tratamento global de exceções

---

## 🏗️ Arquitetura

O projeto segue o padrão **MVC com separação em camadas**:

* **Controller** → Entrada de requisições HTTP
* **Service** → Regras de negócio
* **Repository** → Persistência com Spring Data JPA
* **DTOs** → Transferência e validação de dados
* **Exception Handler** → Tratamento global de erros

---

## 🧠 Modelagem de domínio

Principais entidades:

* `Product`
* `Category`
* `Order`
* `OrderStatus` (Enum)
* `Transaction`
* `User`

### 🔗 Relacionamentos

* Produtos pertencem a categorias
* Pedidos possuem múltiplos produtos
* Pedidos possuem status (enum)
* Pedidos estão associados a usuários
* Transações financeiras estão vinculadas aos pedidos

---

## 🔐 Segurança (JWT)

A API utiliza **Spring Security + JWT** para autenticação.

### Fluxo:

1. Usuário realiza login
2. API gera um token JWT
3. O token é enviado nas requisições via:

   ```
   Authorization: Bearer <token>
   ```
4. Um filtro valida o token em cada requisição
5. O usuário autenticado é carregado no contexto de segurança

### Configuração

```yaml
jwt:
  secret: W9L0VgokpEnRD7UPB8GZex//bS02qRSelATgFcgcqq0=
```

---

## 🗄️ Banco de dados

* PostgreSQL rodando em container Docker
* Gerenciamento via PgAdmin4
* Comunicação entre containers utilizando network Docker

---

## ⚙️ Como executar o projeto

### Pré-requisitos

* Java 17+
* Maven
* Docker e Docker Compose

---

### 🔹 1. Subir banco de dados com Docker

*(Ajuste conforme seu docker-compose, se quiser posso montar pra você)*

```bash
docker run --name postgres-finance \
  -e POSTGRES_DB=finance \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  -p 5432:5432 \
  -d postgres
```

---

### 🔹 2. Clonar o repositório

```bash
git clone https://github.com/Hugoftf/Eccomerce-Finance-API.git
cd Eccomerce-Finance-API
```

---

### 🔹 3. Rodar a aplicação

```bash
mvn spring-boot:run
```

---

## ⚙️ Configuração da aplicação

```yaml
spring:
  application:
    name: API-Controle-Financeiro

  datasource:
    url: jdbc:postgresql://localhost:5432/finance
    username: postgres
    password: postgres

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

---

## 📡 Endpoints principais

### 🔐 Autenticação

| Método | Endpoint       | Descrição                |
| ------ | -------------- | ------------------------ |
| POST   | /auth/register | Registrar usuário        |
| POST   | /auth/login    | Autenticar e gerar token |

---

### 📦 Produtos

| Método | Endpoint  |
| ------ | --------- |
| GET    | /products |
| POST   | /products |

---

### 🛒 Pedidos

| Método | Endpoint |
| ------ | -------- |
| GET    | /orders  |
| POST   | /orders  |

---

*(Ajustar conforme seus controllers reais)*

---

## ⚠️ Tratamento de erros

O projeto possui um **handler global de exceções**, garantindo:

* Respostas padronizadas
* Mensagens claras para o cliente
* Separação entre erro técnico e regra de negócio

---

## 🧪 Validações

Utiliza **Bean Validation com DTOs**, incluindo:

* `@NotNull`
* `@Email`
* `@Size`
* Outras validações customizadas

---

## 💡 Aprendizados

Este projeto permitiu aprofundar conhecimentos em:

* Spring Security e autenticação com JWT
* Modelagem de banco relacional com JPA
* Arquitetura em camadas (MVC)
* Validação de dados com DTOs
* Tratamento global de exceções
* Integração com Docker

---

## 🚀 Melhorias futuras

* Paginação e filtros avançados
* Documentação com Swagger/OpenAPI
* Testes unitários e integração
* Deploy em cloud (AWS, Render, etc)
* Integração com frontend (React)

---

## 👨‍💻 Autor

Desenvolvido por **Hugo Torres**
