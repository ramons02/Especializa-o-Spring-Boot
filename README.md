# API de Autenticação com JWT - Spring Boot

Este projeto é uma **API REST de autenticação** desenvolvida com **Spring Boot**, utilizando **JWT (JSON Web Token)** para controle de acesso e autenticação de usuários.

A aplicação permite:

* Registrar usuários
* Realizar login
* Gerar token JWT
* Proteger rotas da API com autenticação

---

#  Tecnologias utilizadas

* Java 21
* Spring Boot 3
* Spring Security
* JWT (JSON Web Token)
* Spring Data JPA
* PostgreSQL
* Maven

---

#  Estrutura do Projeto

```
src/main/java/com/especializando/demo

controller
 └── AuthController

service
 ├── UsuarioService
 └── UsuarioDetailsService

security
 ├── SecurityConfig
 ├── JwtAuthFilter
 └── JwtUtil

repository
 └── UsuarioRepository

model
 └── Usuarios
```

---

#  Autenticação com JWT

O sistema utiliza **JWT** para autenticação.

Fluxo:

1. Usuário faz **registro**
2. Usuário faz **login**
3. API gera um **Token JWT**
4. O token deve ser enviado no **header Authorization**

Exemplo:

```
Authorization: Bearer SEU_TOKEN_JWT
```

---

#  Endpoints da API

## Registrar usuário

```
POST /auth/register
```

Body:

```json
{
  "username": "ramon",
  "password": "123456"
}
```

Resposta:

```json
{
  "id": 1,
  "username": "ramon"
}
```

---

## Login

```
POST /auth/login
```

Body:

```json
{
  "username": "ramon",
  "password": "123456"
}
```

Resposta:

```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

---

# Acessar rotas protegidas

Enviar o token no header:

```
Authorization: Bearer TOKEN_JWT
```

---

# Como executar o projeto

1. Clonar o repositório

```
git clone https://github.com/seu-usuario/especializando-spring-boot.git
```

2. Entrar na pasta

```
cd especializando-spring-boot
```

3. Executar o projeto

```
mvn spring-boot:run
```

---

# Banco de dados

Configure no `application.properties`:

```
spring.datasource.url=jdbc:postgresql://localhost:5432/seu_banco
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha

spring.jpa.hibernate.ddl-auto=update
```

---

# Testando a API

Você pode testar utilizando:

* Postman
* Insomnia
* cURL

---

# Objetivo do Projeto

Este projeto foi desenvolvido para **estudo de autenticação com Spring Security e JWT**, seguindo boas práticas utilizadas em APIs REST modernas.

---

# Autor

Desenvolvido pelo Estudante **Ramon Silva**
