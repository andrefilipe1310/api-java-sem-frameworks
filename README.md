# API Java Pura (sem frameworks)

Projeto de exemplo de uma API REST escrita em "Java puro" (sem Spring / Spring Boot).  
Usa somente JDK (com.sun.net.httpserver) e bibliotecas padrão. A arquitetura segue separação clara em camadas/adapters:

- adapters/http (RouterAdapter, HttpRequestAdapter, HttpResponseAdapter, controllers)
- services (casos de uso / application services)
- repositories (gateways / persistência) — implementação in-memory de exemplo
- dtos (UserCreateDTO, UserResponseDTO)
- domain / entity (User)
- utils (JsonUtil)

Objetivo: ser um esqueleto simples, legível e testável, com routing declarativo e wiring manual via `Main`.

---

## Visão geral

- Recurso: `User` (id, name, email)
- Operações: CRUD (Listar, Criar, Obter por id, Atualizar, Deletar)
- Persistência: `InMemoryUserRepository` (Map concurrent + AtomicLong)
- HTTP server: `com.sun.net.httpserver.HttpServer` disponível no JDK
- JSON: utilitário minimalista `JsonUtil` (parser/serializer simples). Recomendado trocar por Jackson/Gson para produção.

---

## Estrutura de pacotes (sugestão)

```
src/
  org/example/
    Main.java
    domain/
      User.java
    dtos/
      UserCreateDTO.java
      UserResponseDTO.java
    repositories/
      UserRepository.java
      InMemoryUserRepository.java
    services/
      CreateUserService.java
      FindAllUserService.java
      FindByIdUserService.java
      UpdateUserService.java
      DeleteByIdUserService.java
    adapters/
      RouteAdapter.java
      RouteMatchResult.java
      adapters/http/
        HttpRequestAdapter.java
        HttpResponseAdapter.java
      controllers/
        UserController.java
    utils/
      JsonUtil.java
```

> Observação: ajuste os nomes de pacotes conforme sua preferência (ex.: `adapters` vs `adaptars`). Recomenda-se `adapters`.

---

## Como compilar e rodar

Pré-requisitos: JDK 11+ (recomendo 17).

1. Na raiz do projeto (onde está `src/`):

Unix / Git Bash:
```bash
# compilar todos os .java para a pasta out
find src -name "*.java" > sources.txt
javac -d out @sources.txt
rm sources.txt

# executar
java -cp out org.example.Main
```

Windows (PowerShell):
```powershell
Get-ChildItem -Recurse -Filter *.java -Name | %{ $_ } > sources.txt
javac -d out @sources.txt
del sources.txt

java -cp out org.example.Main
```

Ou compilação simples (dependendo do seu shell):
```bash
javac -d out src/org/example/**/*.java
java -cp out org.example.Main
```

Depois de iniciado, servidor imprime:
```
Server started at http://localhost:8000
```

Para desligar, use Ctrl+C no terminal (o `Main` já registra um shutdown hook que chama `server.stop(...)`).

---

## Endpoints

Base: `http://localhost:8000`

- GET /users  
  - Lista todos os usuários  
  - Status: 200

- POST /users  
  - Cria um usuário  
  - Body (JSON): `{"name":"Alice","email":"a@b.com"}`  
  - Status: 201 (Created) — retorna o objeto criado

- GET /users/{id}  
  - Busca usuário por id (número)  
  - Ex.: `/users/1`  
  - Status: 200 (OK) ou 404 (Not Found)

- PUT /users/{id}  
  - Atualiza campos do usuário (partial update suportado pelo exemplo)  
  - Body: `{"name":"Novo","email":"novo@b.com"}`  
  - Status: 200 ou 404

- DELETE /users/{id}  
  - Remove usuário  
  - Status: 204 (No Content) ou 404

---

## Exemplos (curl)

Criar:
```bash
curl -X POST -H "Content-Type: application/json" \
  -d '{"name":"Alice","email":"a@b.com"}' \
  http://localhost:8000/users
```

Listar:
```bash
curl http://localhost:8000/users
```

Obter:
```bash
curl http://localhost:8000/users/1
```

Atualizar:
```bash
curl -X PUT -H "Content-Type: application/json" \
  -d '{"name":"Alice2"}' \
  http://localhost:8000/users/1
```

Deletar:
```bash
curl -X DELETE http://localhost:8000/users/1
```

---

## Wiring / Composition root

A classe `Main` faz o "wiring" manual:
- instancia repositório (InMemoryUserRepository)
- cria os services passando o repositório
- instancia `UserController` injetando os services
- registra o controller no `HttpServer` com `server.createContext("/users", userController)`

Isso é simples e explícito; para projetos maiores recomendo extrair para uma `ApplicationFactory`/`CompositionRoot`.

---

## Boas práticas e próximos passos

- JSON: trocar `JsonUtil` por Jackson / Gson para robustez.
- Persistência: reimplementar `UserRepository` com JDBC (H2/SQLite/Postgres).
- Validação: criar validators que retornem lista de erros e padronizar respostas 400.
- Logging: adicionar `java.util.logging` ou SLF4J (com dependência).
- Middlewares: implementar wrappers para autenticação, autorização, logging, rate-limiting.
- Testes:
  - Unit tests para `services` (mocks/fakes do repository).
  - Integration tests para `controllers` (usar `HttpRequestAdapter` sem precisar do server).
- Executor: configurar `HttpServer#setExecutor(ExecutorService)` para produção.

---

## Convenções de nomes sugeridas

- Use sufixos para deixar claro o papel:
  - `UserController` — controller / adapter HTTP
  - `CreateUserService` / `FindByIdUserService` — casos de uso / services
  - `UserRepository` (interface) e `InMemoryUserRepository` (implementação)
  - `RouteAdapter`, `RouteMatchResult`, `RouterAdapter` — infra/roteamento
  - `HttpRequestAdapter`, `HttpResponseAdapter` — transport DTOs (adapters)
  - Entidades: `User` (sem sufixo)
