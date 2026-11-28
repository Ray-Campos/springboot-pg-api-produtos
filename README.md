# API de Produtos com Spring Boot e PostgreSQL

API REST desenvolvida para estudo e prática de Java, Spring Boot e persistência de dados com PostgreSQL.

## Instituição

**Instituto Federal do Piauí - Campus Corrente**

**Autores:** Mauro Gutemberg e Ray Arthur

**Professor:** Misael Costa

## Tecnologias

- Java 21
- Spring Boot 3.5.7
- Spring Web
- Spring Data JPA
- Bean Validation
- PostgreSQL
- Maven
- Postman

## Funcionalidades

- Cadastro de produtos
- Listagem de produtos
- Busca de produto por ID
- Atualização de produtos
- Exclusão de produtos
- Filtro de produtos por faixa de preço
- Validação dos dados recebidos pela API

## Pré-requisitos

- Java 21
- Maven (o projeto inclui o Maven Wrapper)
- PostgreSQL
- Git
- Postman, opcional para testar os endpoints

## Configuração do banco de dados

Crie um banco PostgreSQL chamado `api_produtos`:

```sql
CREATE DATABASE api_produtos;
```

Na raiz do projeto, copie o arquivo de exemplo:

```bash
cp .env.example .env
```

Depois, configure suas credenciais no arquivo `.env`:

```properties
DB_NAME=api_produtos
DB_USER=SEU_USUARIO
DB_PASSWORD=SUA_SENHA
```

O Spring Boot usa essas variáveis em `src/main/resources/application.properties` e cria ou atualiza as tabelas automaticamente por meio da configuração `spring.jpa.hibernate.ddl-auto=update`.

## Como executar

Clone o repositório:

```bash
git clone https://github.com/Ray-Campos/springboot-pg-api-produtos.git
cd springboot-pg-api-produtos
```

No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

No Windows:

```bash
mvnw.cmd spring-boot:run
```

A API estará disponível em:

```text
http://localhost:8080
```

## Endpoints

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/produtos` | Cadastra um produto |
| `GET` | `/produtos` | Lista todos os produtos |
| `GET` | `/produtos/{id}` | Busca um produto pelo ID |
| `PUT` | `/produtos/{id}` | Atualiza um produto existente |
| `DELETE` | `/produtos/{id}` | Remove um produto |
| `GET` | `/produtos/filtro-preco?min=100&max=500` | Filtra produtos por faixa de preço |

## Exemplo de produto

```json
{
  "nome": "Teclado",
  "preco": 150.00,
  "quantidade": 10,
  "destaque": true,
  "tamanho": "PEQUENO"
}
```

Os tamanhos disponíveis são: `PEQUENO`, `MEDIO` e `GRANDE`.

## Exemplos de requisição

Cadastrar:

```bash
curl -X POST http://localhost:8080/produtos \
  -H "Content-Type: application/json" \
  -d '{"nome":"Teclado","preco":150.00,"quantidade":10,"destaque":true,"tamanho":"PEQUENO"}'
```

Listar:

```bash
curl http://localhost:8080/produtos
```

Buscar por ID:

```bash
curl http://localhost:8080/produtos/1
```

Filtrar por preço:

```bash
curl "http://localhost:8080/produtos/filtro-preco?min=100&max=500"
```

## Coleção do Postman

Uma coleção para testar a API está disponível em:

```text
postman/api-produtos-inicial.postman_collection.json
```

Importe-a no Postman e use `http://localhost:8080` como valor da variável `baseUrl`.

## Estrutura do projeto

```text
src/main/java/br/edu/ifpi/apiprodutos
├── controller
│   └── ProdutoController.java
├── model
│   ├── Produto.java
│   └── ProdutoEnum.java
├── repository
│   └── ProdutoRepository.java
├── service
│   └── ProdutoService.java
└── ApiProdutosApplication.java
```

## Testes

Execute a suíte de testes com:

```bash
./mvnw test
```
