# Vehicles API

API REST para cadastro de veículos, proprietários, modelos e placas (padrões brasileiro antigo e Mercosul), com autenticação JWT.

**Stack:** Java 17, Spring Boot 3.5, Spring Security, Spring Data JPA, PostgreSQL, H2 (perfil `dev`), JJWT, springdoc.

## Como rodar

### 1. Configure o `.env`

```bash
cp .env.example .env
```

| Variável | Obrigatória | Descrição |
| --- | --- | --- |
| `DB_URL` | sim* | URL JDBC, ex.: `jdbc:postgresql://localhost:5432/vehicles` |
| `DB_USERNAME` | sim* | Usuário do banco |
| `DB_PASSWORD` | sim* | Senha do banco |
| `JWT_SECRET` | sim | Chave em Base64, mínimo de 256 bits |
| `JWT_EXPIRATION_MINUTES` | não | Validade do token (padrão: 30) |
| `ADMIN_LOGIN` / `ADMIN_PASSWORD` | não | Cria o primeiro administrador, se o login não existir |

\* `DB_URL` é ignorada pelo docker-compose, que usa o próprio banco. O perfil `dev` ignora as três.

Gere a chave JWT com:

```bash
openssl rand -base64 64 | tr -d '\r\n'
```

O `.env` não é versionado. Variáveis de ambiente reais têm precedência sobre ele.

### 2. Suba a aplicação

**Docker (API + PostgreSQL):**

```bash
docker compose up --build
```

**Sem Docker, com H2 em memória e dados de exemplo** (exige JDK 17 ou 21 e `JWT_SECRET`):

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

A API responde em `http://localhost:8080`.

### 3. Autentique-se

```bash
curl -X POST http://localhost:8080/api/users/auth \
  -H "Content-Type: application/json" \
  -d '{"login":"<ADMIN_LOGIN>","password":"<ADMIN_PASSWORD>"}'
```

Envie o token recebido no cabeçalho `Authorization: Bearer <token>`.

## Endpoints

| Método | Rota | Acesso |
| --- | --- | --- |
| POST | `/api/users` | Público (`admin: true` só se quem chama for ADMIN) |
| POST | `/api/users/auth` | Público |
| GET | `/api/users`, `/api/users/{id}` | ADMIN |
| GET | `/api/models/{id}`, `/api/models/find/{name}` | Público |
| GET, POST | `/api/models` | ADMIN |
| GET | `/api/vehicles/{plateValue}/{renavam}` | Público |
| GET | `/api/vehicles/owner/{cpf}` | ADMIN |
| GET | `/api/vehicles/all`, `/api/vehicles/{id}` | ADMIN |
| POST, PATCH | `/api/vehicles` | ADMIN |
| GET | `/api/owners/{id}` | ADMIN |
| GET | `/api/plates/{id}` | ADMIN |

O `PATCH /api/vehicles` troca uma placa do padrão antigo por uma Mercosul e guarda a anterior. A especificação OpenAPI fica em `/v3/api-docs` e também exige ADMIN.

## Arquitetura

Aplicação em camadas, no pacote `com.micron.vehicles`:

```
rest/                  Controllers e tratamento global de erros (rest/errors)
  └─ repositorys/service/   Regras de negócio e transações
       └─ repositorys/      Interfaces Spring Data JPA
domain/                Entidades, DTOs, enums e geradores de placa e renavam
security/jwt/          Emissão, validação e filtro do token
config/                Segurança, OpenAPI, primeiro admin e dados do perfil dev
exception/             Exceções de negócio
```

Em cada requisição, o `JwtAuthFilter` valida o token e carrega o usuário, o `SecurityConfig` autoriza a rota e só então o controller chama o serviço.

## Decisões

- **Segredos obrigatórios e sem valor padrão.** A API não sobe se faltar um segredo ou se a chave JWT for fraca.
- **CPF só para ADMIN.** Não há vínculo entre usuário e proprietário no modelo, então não é possível liberar "apenas os próprios veículos". Liberar para USER equivaleria a abrir a todos, pois o cadastro é público.
- **Regras específicas antes das genéricas.** `/owner/{cpf}` também casa com `/{plateValue}/{renavam}`. A ordem no `SecurityConfig` importa.
- **Negar por padrão.** Toda rota não listada exige ADMIN.
- **`ddl-auto=update` só no compose.** Fora dele é `none`, e o esquema precisa existir. Migrations (Flyway) são o próximo passo natural.
- **Imagem Docker em dois estágios.** O jar é compilado no build, sem depender de `target/` versionado, e roda sem root.

## Problemas conhecidos

- `GET /api/plates/{id}` retorna 500: o serviço não é injetado no `PlateController` (falta `final` no campo).
- As respostas de `/api/models` trazem `fabricationYear` e `modelYear` invertidos.
- `purchaseDate` volta com um dia a menos quando a JVM roda em fuso negativo, como o de Brasília.
- A consulta pública por placa e renavam devolve nome e CPF do proprietário.
- O teste `contextLoads` usa a configuração real, inclusive o banco apontado no `.env`. Para compilar sem ele: `./mvnw -DskipTests package`.
