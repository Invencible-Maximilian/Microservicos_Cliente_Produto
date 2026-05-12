# Microserviços Spring Boot — br.com.maxw

Dois microserviços independentes com Spring Boot 3 + MongoDB.

---

## Estrutura dos Projetos

```
.
├── docker-compose.yml          ← Sobe os bancos MongoDB
├── cliente-service/            ← Porta 8081
│   └── src/main/java/br/com/maxw/cliente/
│       ├── domain/             ← Entidades (Cliente, Endereco)
│       ├── repository/         ← Interfaces MongoRepository
│       ├── service/            ← Interface + Implementação
│       ├── controller/         ← REST Controllers
│       └── exception/          ← Exceções + GlobalExceptionHandler
└── produto-service/            ← Porta 8082
    └── src/main/java/br/com/maxw/produto/
        ├── domain/             ← Entidade (Produto)
        ├── repository/         ← Interface MongoRepository
        ├── service/            ← Interface + Implementação
        ├── controller/         ← REST Controllers
        └── exception/          ← Exceções + GlobalExceptionHandler
```

---

## Como Rodar

### 1. Subir o MongoDB com Docker
```bash
docker-compose up -d
```

### 2. Rodar o cliente-service
```bash
cd cliente-service
./mvnw spring-boot:run
# Acesse: http://localhost:8081/api/clientes
```

### 3. Rodar o produto-service
```bash
cd produto-service
./mvnw spring-boot:run
# Acesse: http://localhost:8082/api/produtos
```

### 4. Mongo Express (UI)
Acesse http://localhost:8085 | usuário: admin | senha: admin123

---

## Endpoints — Cliente Service (porta 8081)

| Método | Endpoint                        | Descrição                  |
|--------|---------------------------------|----------------------------|
| POST   | /api/clientes                   | Criar cliente              |
| GET    | /api/clientes                   | Listar todos               |
| GET    | /api/clientes/{id}              | Buscar por ID              |
| GET    | /api/clientes/email/{email}     | Buscar por e-mail          |
| GET    | /api/clientes/buscar?nome=      | Buscar por nome            |
| GET    | /api/clientes/ativos            | Listar ativos              |
| PUT    | /api/clientes/{id}              | Atualizar cliente          |
| DELETE | /api/clientes/{id}              | Deletar cliente            |

### Exemplo de payload — POST /api/clientes
```json
{
  "nome": "João Silva",
  "email": "joao@email.com",
  "cpf": "123.456.789-00",
  "telefone": "(11) 99999-0000",
  "endereco": {
    "logradouro": "Rua das Flores",
    "numero": "100",
    "bairro": "Centro",
    "cidade": "São Paulo",
    "estado": "SP",
    "cep": "01310-100"
  }
}
```

---

## Endpoints — Produto Service (porta 8082)

| Método | Endpoint                          | Descrição                  |
|--------|-----------------------------------|----------------------------|
| POST   | /api/produtos                     | Criar produto              |
| GET    | /api/produtos                     | Listar todos               |
| GET    | /api/produtos/{id}                | Buscar por ID              |
| GET    | /api/produtos/sku/{sku}           | Buscar por SKU             |
| GET    | /api/produtos/buscar?nome=        | Buscar por nome            |
| GET    | /api/produtos/categoria/{cat}     | Buscar por categoria       |
| GET    | /api/produtos/ativos              | Listar ativos              |
| GET    | /api/produtos/preco?min=&max=     | Buscar por faixa de preço  |
| PUT    | /api/produtos/{id}                | Atualizar produto          |
| PATCH  | /api/produtos/{id}/estoque        | Atualizar estoque          |
| DELETE | /api/produtos/{id}                | Deletar produto            |

### Exemplo de payload — POST /api/produtos
```json
{
  "nome": "Notebook Dell",
  "descricao": "Intel i7, 16GB RAM, 512GB SSD",
  "preco": 4599.90,
  "estoque": 15,
  "categoria": "Informatica",
  "sku": "NOTE-DELL-001"
}
```

### PATCH /api/produtos/{id}/estoque
```json
{ "quantidade": 50 }
```

---

## Dependências utilizadas

- Spring Boot 3.2.5
- Spring Web
- Spring Data MongoDB
- Spring Validation
- Lombok
- DevTools
