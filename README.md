# CadControl

API REST desenvolvida com Java e Spring Boot para gerenciamento de clientes.

O projeto foi desenvolvido com o objetivo de aplicar conceitos de desenvolvimento backend, arquitetura em camadas, persistência de dados, validações e testes automatizados.

## Tecnologias utilizadas

- **Java 25**
- **Spring Boot 4.1.2**
- **Spring Data JPA**
- **Hibernate**
- **PostgreSQL**
- **Supabase**
- **H2 Database**
- **Maven**
- **JUnit 5**
- **Mockito**
- **Bean Validation**

## Funcionalidades

- Cadastro de clientes.
- Consulta de todos os clientes.
- Busca de clientes por ID.
- Atualização parcial de informações (PATCH).
- Exclusão de clientes.
- Validação de CPF e CNPJ.
- Validação dos dados recebidos pela API.
- Tratamento global de exceções.
- Persistência de dados utilizando Spring Data JPA.

## Estrutura do projeto

O projeto está organizado em camadas para separar as responsabilidades da aplicação.

```text
src
├── main
│   ├── java
│   │   └── com.saulo.cadcontrol
│   │       ├── controllers
│   │       ├── dtos
│   │       ├── exceptions
│   │       ├── models
│   │       ├── repository
│   │       └── services
│   │
│   └── resources
│       ├── application.properties
│       └── application-test.properties
│
└── test
    └── java
        └── com.saulo.cadcontrol
            ├── controllers
            ├── repository
            └── services
```

## Endpoints

A API utiliza o prefixo `/clients`.

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/clients` | Lista todos os clientes |
| GET | `/clients/{id}` | Busca cliente por ID |
| POST | `/clients` | Cadastra um cliente |
| PATCH | `/clients/{id}` | Atualiza informações do cliente |
| DELETE | `/clients/{id}` | Exclui um cliente |

### Exemplo de cadastro

**POST /clients**

Requisição:

```json
{
  "name": "Carlos",
  "aniversario": "2000-10-02",
  "cpfCnpj": "999999999999"
}
```

Exemplo de resposta:

```json
{
  "id": 1,
  "name": "Carlos",
  "aniversario": "2000-10-02",
  "cpfCnpj": "9999999999999"
}
```

## Banco de dados

O projeto utiliza dois ambientes:

**Produção**
- PostgreSQL hospedado no Supabase.

**Testes**
- H2 Database.
- Configuração separada através de `application-test.properties`.

As credenciais e configurações de conexão devem ser fornecidas através das propriedades ou variáveis de ambiente correspondentes.

## Testes automatizados

Foram desenvolvidos testes utilizando JUnit 5 e Mockito.

### Testes unitários

Utilizam Mockito para simular as dependências do `ClientService`, verificando regras de negócio e comportamentos esperados.

### Testes de persistência

Utilizam `@DataJpaTest` e H2 para verificar operações do `ClientRepository`, incluindo:

- Salvamento de clientes.
- Busca por ID.
- Listagem.
- Atualização.
- Exclusão.
- Cenários de registros inexistentes.

### Testes de integração

A estrutura de testes de integração pode utilizar Spring Boot Test e MockMvc para verificar os endpoints HTTP e a comunicação entre as camadas da aplicação.

## Como executar o projeto

### Pré-requisitos

- Java 25 ou versão compatível com o projeto.
- Maven.
- Banco PostgreSQL configurado para o ambiente de execução.

### Clonar o repositório

```bash
git clone URL_DO_SEU_REPOSITORIO
```

### Acessar a pasta

```bash
cd cadcontrol
```

### Executar a aplicação

Configure as propriedades de conexão com o banco de dados e execute:

```bash
mvn spring-boot:run
```

### Executar os testes

```bash
mvn test
```

Para executar a aplicação utilizando o profile de testes:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=test
```

## Objetivo do projeto

O CadControl foi desenvolvido como projeto de aprendizado e portfólio, com foco no desenvolvimento backend utilizando Java e Spring Boot.

Durante seu desenvolvimento foram aplicados conceitos de orientação a objetos, APIs REST, arquitetura em camadas, persistência de dados, validações e testes automatizados.

---

Desenvolvido por Saulo Arlindo Pereira Mota

Tecnologias: Java | Spring Boot | PostgreSQL | JPA | JUnit | Mockito
