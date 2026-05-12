# 🍃 Microserviços Spring Boot — br.com.maxw

> Projeto de estudo para o curso Full Stack Java — EBAC  
> Dois microserviços independentes com Spring Boot 3, MongoDB e Docker

---

## 📋 Índice

- [Visão Geral](#-visão-geral)
- [Tecnologias Utilizadas](#-tecnologias-utilizadas)
- [Arquitetura do Projeto](#-arquitetura-do-projeto)
- [Estrutura de Pastas](#-estrutura-de-pastas)
- [Pré-requisitos](#-pré-requisitos)
- [Como Rodar o Projeto](#-como-rodar-o-projeto)
- [Endpoints Disponíveis](#-endpoints-disponíveis)
- [Exemplos de Requisição](#-exemplos-de-requisição)
- [Tratamento de Erros](#-tratamento-de-erros)
- [Padrões e Boas Práticas Utilizados](#-padrões-e-boas-práticas-utilizados)

---

## 🔭 Visão Geral

Este projeto é composto por dois microserviços RESTful independentes:

| Serviço | Responsabilidade | Porta | Banco |
|---|---|---|---|
| `cliente-service` | Gerenciar clientes e endereços | `8081` | `clientedb` |
| `produto-service` | Gerenciar produtos e estoque | `8082` | `produtodb` |

Cada serviço possui seu próprio banco de dados MongoDB, seguindo o princípio de **isolamento de dados** em arquiteturas de microserviços. A comunicação com os serviços é feita via **API REST** no formato **JSON**.

---

## 🛠 Tecnologias Utilizadas

### ☕ Java 17
Versão LTS (Long Term Support) do Java. Traz melhorias de performance, novos recursos de linguagem como *records*, *sealed classes* e *pattern matching*, além de ser a versão base recomendada para o Spring Boot 3.

### 🍃 Spring Boot 3.2.5
Framework principal do projeto. O Spring Boot simplifica a criação de aplicações Java ao fornecer configuração automática (*auto-configuration*), servidor embutido (Tomcat) e um ecossistema completo de dependências prontas para uso.

Módulos utilizados:

- **Spring Web** — Criação de APIs REST com `@RestController`, `@GetMapping`, `@PostMapping`, etc.
- **Spring Data MongoDB** — Abstração para acesso ao MongoDB. Permite criar repositórios com simples interfaces, sem necessidade de escrever queries manuais.
- **Spring Validation** — Validação de dados de entrada com anotações como `@NotBlank`, `@Email`, `@DecimalMin`, entre outras. Integrada diretamente nas entidades.

### 🍃 MongoDB
Banco de dados **NoSQL orientado a documentos**. Em vez de tabelas e linhas (como no SQL), o MongoDB armazena dados em documentos **BSON** (semelhante a JSON), o que torna o schema flexível e muito adequado para microserviços. Cada serviço usa uma *database* separada:

- `clientedb` → coleção `clientes`
- `produtodb` → coleção `produtos`

### 🔧 Lombok
Biblioteca que elimina código repetitivo (*boilerplate*) em Java através de anotações. Com ela evitamos escrever getters, setters, construtores e builders manualmente:

| Anotação | O que faz |
|---|---|
| `@Data` | Gera getters, setters, `equals`, `hashCode` e `toString` |
| `@Builder` | Implementa o padrão Builder para criação de objetos |
| `@NoArgsConstructor` | Gera construtor sem argumentos |
| `@AllArgsConstructor` | Gera construtor com todos os argumentos |
| `@RequiredArgsConstructor` | Gera construtor apenas com campos `final` (usado para injeção de dependência) |
| `@Slf4j` | Injeta um logger `log` na classe sem precisar declarar manualmente |

### 🐳 Docker & Docker Compose
**Docker** é uma plataforma de containerização que empacota a aplicação e todas as suas dependências em um ambiente isolado chamado *container*. Isso garante que o ambiente seja sempre igual, independentemente da máquina.

O **Docker Compose** orquestra múltiplos containers a partir de um arquivo `.yml`. Neste projeto é usado para subir as instâncias do MongoDB sem necessidade de instalação local.

---

## 🏗 Arquitetura do Projeto

```
[ Cliente HTTP ]
       │
       ▼
┌──────────────────────┐      ┌──────────────────────┐
│   cliente-service    │      │   produto-service    │
│      porta 8081      │      │      porta 8082      │
│                      │      │                      │
│  Controller (REST)   │      │  Controller (REST)   │
│       │              │      │       │              │
│  Service (lógica)    │      │  Service (lógica)    │
│       │              │      │       │              │
│  Repository (dados)  │      │  Repository (dados)  │
└──────────┬───────────┘      └──────────┬───────────┘
           │                             │
           ▼                             ▼
    ┌─────────────┐               ┌─────────────┐
    │  MongoDB    │               │  MongoDB    │
    │ clientedb   │               │  produtodb  │
    │  :27017     │               │  :27018     │
    └─────────────┘               └─────────────┘
```

---

## 📁 Estrutura de Pastas

Ambos os serviços seguem exatamente a mesma organização de pacotes:

```
cliente-service/
└── src/main/java/br/com/maxw/cliente/
    ├── ClienteApplication.java        ← Ponto de entrada da aplicação
    │
    ├── domain/
    │   ├── Cliente.java               ← Entidade principal (documento MongoDB)
    │   └── Endereco.java              ← Objeto embutido (embedded document)
    │
    ├── repository/
    │   └── ClienteRepository.java     ← Interface que estende MongoRepository
    │
    ├── service/
    │   ├── ClienteService.java        ← Interface com os contratos de negócio
    │   └── ClienteServiceImpl.java    ← Implementação da lógica de negócio
    │
    ├── controller/
    │   └── ClienteController.java     ← Endpoints REST da API
    │
    └── exception/
        ├── ClienteNotFoundException.java       ← Exceção para recurso não encontrado
        ├── ClienteAlreadyExistsException.java  ← Exceção para duplicidade
        └── GlobalExceptionHandler.java         ← Tratamento centralizado de erros
```

> O `produto-service` segue a mesma estrutura, substituindo `cliente` por `produto`.

---

## ✅ Pré-requisitos

Certifique-se de ter instalado em sua máquina:

- [Java 17+](https://adoptium.net/)
- [Maven 3.8+](https://maven.apache.org/) *(ou usar o `./mvnw` incluso no projeto)*
- [Docker Desktop](https://www.docker.com/products/docker-desktop/)
- [Git](https://git-scm.com/)

Para verificar se estão instalados corretamente:

```bash
java -version
mvn -version
docker -v
docker compose version
```

---

## 🚀 Como Rodar o Projeto

### Passo 1 — Clonar o repositório

```bash
git clone https://github.com/seu-usuario/microservicos-maxw.git
cd microservicos-maxw
```

### Passo 2 — Subir os bancos de dados com Docker

O arquivo `docker-compose.yml` sobe dois containers MongoDB e o Mongo Express (interface visual):

```bash
docker-compose up -d
```

Aguarde até ver os containers ativos:

```bash
docker ps
# CONTAINER ID   IMAGE          PORTS                    NAMES
# ...            mongo:7.0      0.0.0.0:27017->27017...  mongodb-cliente
# ...            mongo:7.0      0.0.0.0:27018->27017...  mongodb-produto
# ...            mongo-express  0.0.0.0:8085->8081...    mongo-express
```

> **Mongo Express** é uma interface web para visualizar e gerenciar os dados do MongoDB.  
> Acesse: [http://localhost:8085](http://localhost:8085) | Usuário: `admin` | Senha: `admin123`

### Passo 3 — Rodar o cliente-service

Abra um terminal e execute:

```bash
cd cliente-service
./mvnw spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8081`

### Passo 4 — Rodar o produto-service

Abra **outro terminal** e execute:

```bash
cd produto-service
./mvnw spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8082`

### Passo 5 — Parar os containers

Ao terminar os estudos, pare os containers com:

```bash
docker-compose down
```

Para também remover os volumes (apagar os dados do banco):

```bash
docker-compose down -v
```

---

## 📡 Endpoints Disponíveis

### Cliente Service — `http://localhost:8081`

| Método HTTP | Endpoint | Descrição |
|---|---|---|
| `POST` | `/api/clientes` | Cria um novo cliente |
| `GET` | `/api/clientes` | Lista todos os clientes |
| `GET` | `/api/clientes/{id}` | Busca cliente pelo ID |
| `GET` | `/api/clientes/email/{email}` | Busca cliente pelo e-mail |
| `GET` | `/api/clientes/buscar?nome=João` | Busca clientes pelo nome (parcial) |
| `GET` | `/api/clientes/ativos` | Lista apenas clientes ativos |
| `PUT` | `/api/clientes/{id}` | Atualiza todos os dados do cliente |
| `DELETE` | `/api/clientes/{id}` | Remove o cliente |

### Produto Service — `http://localhost:8082`

| Método HTTP | Endpoint | Descrição |
|---|---|---|
| `POST` | `/api/produtos` | Cria um novo produto |
| `GET` | `/api/produtos` | Lista todos os produtos |
| `GET` | `/api/produtos/{id}` | Busca produto pelo ID |
| `GET` | `/api/produtos/sku/{sku}` | Busca produto pelo SKU |
| `GET` | `/api/produtos/buscar?nome=Notebook` | Busca produtos pelo nome (parcial) |
| `GET` | `/api/produtos/categoria/{categoria}` | Lista produtos por categoria |
| `GET` | `/api/produtos/ativos` | Lista apenas produtos ativos |
| `GET` | `/api/produtos/preco?min=100&max=500` | Filtra produtos por faixa de preço |
| `PUT` | `/api/produtos/{id}` | Atualiza todos os dados do produto |
| `PATCH` | `/api/produtos/{id}/estoque` | Atualiza apenas o estoque |
| `DELETE` | `/api/produtos/{id}` | Remove o produto |

---

## 📝 Exemplos de Requisição

### Criar um Cliente — `POST /api/clientes`

```json
{
  "nome": "João Silva",
  "email": "joao.silva@email.com",
  "cpf": "123.456.789-00",
  "telefone": "(11) 99999-0000",
  "endereco": {
    "logradouro": "Rua das Flores",
    "numero": "100",
    "complemento": "Apto 12",
    "bairro": "Centro",
    "cidade": "São Paulo",
    "estado": "SP",
    "cep": "01310-100"
  }
}
```

**Resposta de sucesso — `201 Created`:**
```json
{
  "id": "664abc123def456789012345",
  "nome": "João Silva",
  "email": "joao.silva@email.com",
  "cpf": "123.456.789-00",
  "telefone": "(11) 99999-0000",
  "endereco": { "..." },
  "ativo": true
}
```

---

### Criar um Produto — `POST /api/produtos`

```json
{
  "nome": "Notebook Dell Inspiron",
  "descricao": "Intel i7, 16GB RAM, 512GB SSD",
  "preco": 4599.90,
  "estoque": 15,
  "categoria": "Informatica",
  "sku": "NOTE-DELL-001"
}
```

---

### Atualizar Estoque — `PATCH /api/produtos/{id}/estoque`

```json
{
  "quantidade": 50
}
```

---

## ⚠️ Tratamento de Erros

Todos os erros retornam um JSON padronizado com `status`, `message` e `timestamp`:

**Recurso não encontrado — `404 Not Found`:**
```json
{
  "status": 404,
  "message": "Cliente não encontrado com ID: 664abc123",
  "timestamp": "2024-05-10T14:30:00"
}
```

**Dado duplicado — `409 Conflict`:**
```json
{
  "status": 409,
  "message": "E-mail já cadastrado: joao@email.com",
  "timestamp": "2024-05-10T14:30:00"
}
```

**Validação inválida — `400 Bad Request`:**
```json
{
  "email": "E-mail inválido",
  "nome": "Nome é obrigatório"
}
```

---

## 📐 Padrões e Boas Práticas Utilizados

### Arquitetura em Camadas (Layered Architecture)
O projeto separa as responsabilidades em camadas bem definidas: `Controller → Service → Repository`. Cada camada conhece apenas a camada imediatamente abaixo, evitando acoplamento desnecessário.

### Interface + Implementação no Service
A camada de serviço é composta por uma **interface** (`ClienteService`) e sua **implementação** (`ClienteServiceImpl`). Isso segue o princípio da **Inversão de Dependência** (letra D do SOLID) e facilita a criação de testes unitários com *mocks*.

### Injeção de Dependência por Construtor
Utilizamos `@RequiredArgsConstructor` do Lombok em vez de `@Autowired` em campo. Essa é a forma recomendada pelo próprio Spring, pois garante imutabilidade e facilita os testes.

### Exceções Customizadas + GlobalExceptionHandler
Em vez de lançar exceções genéricas, criamos classes específicas (`ClienteNotFoundException`, `ProdutoAlreadyExistsException`, etc.) e centralizamos o tratamento com `@RestControllerAdvice`, garantindo respostas consistentes para o cliente da API.

### Logging com SLF4J
Todas as operações importantes são registradas com `@Slf4j`, o que facilita o monitoramento e depuração em ambientes reais.

### Índices no MongoDB
Os campos `email`, `cpf` e `sku` possuem `@Indexed(unique = true)`, garantindo unicidade e melhor performance nas buscas por esses campos.

---

## 👨‍💻 Autor

Desenvolvido como exercício prático do curso **Desenvolvimento Full Stack Java** da **EBAC**.
