## Auth Service – JWT e RBAC (Java + Spring Security)

## Visão Geral

Serviço de autenticação e autorização com cadastro, login, refresh token e perfis de acesso.

## Funcionalidades

* Registro de usuário
* Login e emissão de JWT
* Refresh token
* Perfis ADMIN e USER
* Rotas públicas e protegidas

## Tecnologias Utilizadas

* Java 21
* Spring Boot 3
* Spring Security 6 + JWT
* PostgreSQL
* Flyway
* JUnit 5

## Pré-requisitos

* JDK 21
* Docker e Docker Compose
* Maven

## Como Executar

```bash
git clone https://github.com/seu-usuario/auth-service-java.git
cd auth-service-java
docker compose up -d
mvn spring-boot:run
```

Swagger:

```
http://localhost:8081/swagger-ui/index.html
```

## Scripts Disponíveis

* `mvn spring-boot:run`
* `mvn test`
* `mvn package`

## Estrutura do Projeto

```
src/main/java/.../security/
src/main/java/.../controller/
src/main/java/.../service/
src/main/java/.../repository/
src/main/resources/db/migration/
```

## Habilidades Demonstradas

* Spring Security moderno
* JWT, refresh token e RBAC
* Boas práticas de segurança

---
