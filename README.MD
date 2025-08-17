# Desafio Biblioteca - API de Empréstimos de Livros

Este projeto é uma aplicação de gestão de biblioteca que permite realizar empréstimos e devoluções de livros. A aplicação também integra a API do Google Books para consulta de informações dos livros.

O backend é desenvolvido em **Spring Boot** com **Maven**, e a aplicação é executada utilizando **Docker** via `docker-compose`.

---

## Pré-requisitos

Antes de rodar o projeto, certifique-se de ter instalado:

* [Docker](https://docs.docker.com/get-docker/)
* [Docker Compose](https://docs.docker.com/compose/install/)

---

## Estrutura do projeto

```
.
├── desafio-api/       # Backend Spring Boot
├── desafio-app/       # Frontend (React/Next.js)
├── docker-compose.yml
└── README.md
```

---

## Rodando a aplicação

### 1. Rodando via Docker

Na raiz do projeto, execute:

```bash
docker-compose up --build
```

Isso irá:

* Subir um container MySQL com a base de dados inicializada
* Subir o backend Spring Boot
* Subir o frontend React/Next.js

O backend ficará disponível em: `http://localhost:8080`
O frontend ficará disponível em: `http://localhost:3000`

---

### 2. Rodando os testes do backend

Para executar os testes do backend, navegue até a pasta `desafio-api` e rode:

```bash
mvn test
```
---

## API - Empréstimos

### Base URL

```
http://localhost:8080/api/emprestimos
```

### Endpoints

#### Listar empréstimos

```
GET /api/emprestimos
```

**Parâmetros:**

* `pageable` (opcional) - parâmetros de paginação do Spring Data, ex.: `?page=0&size=10`

**Resposta (200 OK):**

```json
{
  "content": [
    {
      "id": 1,
      "usuario": {
        "id": 1,
        "nome": "Fulano",
        "email": "fulano@email.com"
      },
      "livro": {
        "id": 1,
        "titulo": "Exemplo Livro",
        "autor": "Autor Exemplo"
      },
      "dataEmprestimo": "2025-08-17T20:00:00",
      "dataDevolucao": null,
      "status": "EM_ANDAMENTO"
    }
  ]
  ...
}
```

#### Criar empréstimo

```
POST /api/emprestimos
```

**Body (JSON):**

```json
{
  "idUsuario": 1,
  "idLivro": 2,
  "dataEmprestimo": "2025-08-17T20:00:00"
}
```

**Resposta:**

* `201 Created` em caso de sucesso
* Pode lançar `IllegalStateException` ou `IllegalArgumentException` caso o empréstimo não seja válido.

#### Devolver livro

```
PUT /api/emprestimos/devolver/{id}
```

**Path Parameter:**

* `id` - ID do empréstimo a ser devolvido

**Resposta:**

* `200 OK` em caso de sucesso

---

## API - Livros

### Base URL

```
http://localhost:8080/api/books
```

### Endpoints

#### Listar livros

```
GET /api/books
```

**Parâmetros:**

* `pageable` (opcional) - parâmetros de paginação do Spring Data

**Resposta (200 OK):**

```json
{
  "content": [
    {
      "id": 1,
      "titulo": "Exemplo Livro",
      "autor": "Autor Exemplo",
      "isbn": "1234567890",
      "dataPublicacao": "2020-01-01T00:00:00",
      "categoria": "Ficção",
      "isRecomendado": true
    }
  ]
  ...
}
```

#### Recomendação de livros para usuário

```
GET /api/books/recomendacao/{idUsuario}
```

**Path Parameter:**

* `idUsuario` - ID do usuário para receber recomendações

**Resposta (200 OK):**
Uma lista de `LivroResponse` recomendados para o usuário.

#### Buscar livros no Google Books

```
GET /api/books/google-books?titulo={titulo}
```

**Query Parameter:**

* `titulo` - título do livro para pesquisa

**Resposta (200 OK):**
Uma lista de `LivroGoogleBooksResponse` com dados do Google Books.

#### Criar livro

```
POST /api/books
```

**Body (JSON):**

```json
{
  "titulo": "Novo Livro",
  "autor": "Autor Exemplo",
  "isbn": "9876543210",
  "dataPublicacao": "2025-08-17T00:00:00",
  "categoria": "Ficção"
}
```

**Resposta:**

* `201 Created` retornando o livro criado

#### Atualizar livro

```
PUT /api/books/{id}
```

**Path Parameter:**

* `id` - ID do livro a ser atualizado

**Body:** Igual ao criar livro

**Resposta:**

* `200 OK` retornando o livro atualizado

#### Deletar livro

```
DELETE /api/books/{id}
```

**Path Parameter:**

* `id` - ID do livro a ser deletado

**Resposta:**

* `204 No Content` em caso de sucesso

---

## API - Usuários

### Base URL

```
http://localhost:8080/api/usuarios
```

### Endpoints

#### Listar usuários

```
GET /api/usuarios
```

**Parâmetros:**

* `pageable` (opcional) - parâmetros de paginação do Spring Data

**Resposta (200 OK):**

```json
{
  "content": [
    {
      "id": 1,
      "nome": "Fulano",
      "email": "fulano@email.com",
      "dataCadastro": "2025-08-17T20:00:00",
      "telefone": "11999999999"
    }
  ]
  ...
}
```

#### Criar usuário

```
POST /api/usuarios
```

**Body (JSON):**

```json
{
  "nome": "Fulano",
  "email": "fulano@email.com",
  "dataCadastro": "2025-08-17T20:00:00",
  "telefone": "11999999999"
}
```

**Resposta:**

* `201 Created` retornando o usuário criado

#### Atualizar usuário

```
PUT /api/usuarios/{id}
```

**Path Parameter:**

* `id` - ID do usuário a ser atualizado

**Body:** Igual ao criar usuário

**Resposta:**

* `200 OK` retornando o usuário atualizado

#### Deletar usuário

```
DELETE /api/usuarios/{id}
```

**Path Parameter:**

* `id` - ID do usuário a ser deletado

**Resposta:**

* `204 No Content` em caso de sucesso

---

### Modelos de dados

#### UsuarioSaveRequest

```json
{
  "id": "Long (opcional)",
  "nome": "String",
  "email": "String",
  "dataCadastro": "LocalDateTime",
  "telefone": "String"
}
```

#### UsuarioResponse

```json
{
  "id": "Long",
  "nome": "String",
  "email": "String",
  "dataCadastro": "LocalDateTime",
  "telefone": "String"
}
```

---

## Observações

* A aplicação utiliza MySQL 8.
* O backend espera o MySQL estar disponível antes de iniciar.
---

Feito com 💜 por Rian Mendes