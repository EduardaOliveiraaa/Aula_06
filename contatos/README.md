# 📒 Sistema de Cadastro de Contatos

API REST para gerenciamento de contatos pessoais, desenvolvida com **Spring Boot** e **Spring Data JPA**.

---

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Versão |
|---|---|
| Java | 17 |
| Spring Boot | 3.2.0 |
| Spring Data JPA | 3.2.0 |
| H2 Database | Em memória |
| Springdoc OpenAPI (Swagger) | 2.3.0 |
| Lombok | Mais recente |

---

## ▶️ Como Executar

### Pré-requisitos
- Java 17+
- Maven 3.8+

### Passos

```bash
# Clone o repositório
git clone <url-do-repositorio>
cd contatos

# Execute a aplicação
./mvnw spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

---

## 📖 Documentação da API

Acesse o Swagger UI em:
```
http://localhost:8080/swagger-ui.html
```

Acesse o JSON da API em:
```
http://localhost:8080/api-docs
```

---

## 🗄️ Console H2 (Banco de Dados)

Acesse o console do banco em memória:
```
http://localhost:8080/h2-console
```
- **JDBC URL:** `jdbc:h2:mem:contatosdb`
- **Usuário:** `sa`
- **Senha:** *(deixar em branco)*

---

## 📌 Endpoints da API

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `GET` | `/api/contatos` | Listar todos os contatos |
| `GET` | `/api/contatos/{id}` | Buscar contato por ID |
| `GET` | `/api/contatos/pesquisa?nome=...` | Pesquisar contatos por nome |
| `POST` | `/api/contatos` | Criar novo contato |
| `PUT` | `/api/contatos/{id}` | Atualizar contato |
| `DELETE` | `/api/contatos/{id}` | Deletar contato |

---

## 📦 Exemplos de Requisições

### Criar contato (`POST /api/contatos`)
```json
{
  "nome": "Maria Silva",
  "email": "maria.silva@email.com",
  "telefone": "(11) 99999-9999"
}
```

### Atualizar contato (`PUT /api/contatos/1`)
```json
{
  "nome": "Maria Silva Santos",
  "email": "maria.santos@email.com",
  "telefone": "(11) 88888-8888"
}
```

### Resposta de sucesso
```json
{
  "id": 1,
  "nome": "Maria Silva",
  "email": "maria.silva@email.com",
  "telefone": "(11) 99999-9999",
  "dataCadastro": "2024-01-15T10:30:00"
}
```

### Resposta de erro (404)
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "erro": "Recurso não encontrado",
  "mensagem": "Contato não encontrado com ID: 99"
}
```

---

## 🗂️ Estrutura do Projeto

```
src/main/java/com/example/contatos/
├── ContatosApplication.java        # Classe principal
├── config/
│   └── SwaggerConfig.java          # Configuração do Swagger
├── controller/
│   └── ContatoController.java      # Endpoints REST
├── entity/
│   └── Contato.java                # Entidade JPA
├── exception/
│   ├── ContatoNotFoundException.java
│   └── GlobalExceptionHandler.java
├── repository/
│   └── ContatoRepository.java      # Queries JPA
└── service/
    └── ContatoService.java         # Regras de negócio
```
