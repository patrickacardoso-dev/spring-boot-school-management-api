# Sistema de Gerenciamento Escolar | Spring Boot

Aplicação full stack desenvolvida em Java com Spring Boot e MySQL,
voltada ao gerenciamento de alunos, utilizando uma API REST
com arquitetura em camadas e interface web responsiva.

## Tecnologias utilizadas

- Java 25
- Spring Boot 4.2.0
- Spring Web MVC
- Spring Data JPA
- Hibernate
- Jakarta Bean Validation
- MySQL
- Maven
- HTML5
- JavaScript
- Bootstrap 5
- Git e GitHub

## Funcionalidades

- Cadastro de alunos
- Listagem de alunos
- Atualização de dados
- Exclusão de alunos
- Validação de dados
- Tratamento de erros HTTP
- Integração com banco de dados MySQL
- Interface web responsiva
- Configuração de senha por variável de ambiente

## Arquitetura do projeto

O projeto utiliza arquitetura em camadas, separando
as responsabilidades da aplicação.

- Controller: gerenciamento das requisições HTTP.
- Service: regras de negócio.
- Repository: operações de persistência.
- Entity: representação dos dados no banco.
- DTO: transferência e validação dos dados.

## Estrutura do projeto

```text
src/
├── main/
│   ├── java/com/patrick/demo/
│   │   ├── DemoApplication.java
│   │   ├── Aluno.java
│   │   ├── AlunoController.java
│   │   ├── AlunoRepository.java
│   │   └── AlunoService.java
│   └── resources/
│       ├── static/
│       │   └── index.html
│       └── application.properties
└── test/

pom.xml
README.md
.gitignore
```

## Endpoints da API

| Método | Endpoint | Descrição | Status |
|--------|----------|-----------|--------|
| GET | /alunos | Listar alunos | 200 |
| POST | /alunos | Cadastrar aluno | 201 |
| PUT | /alunos/{id} | Atualizar aluno | 200 |
| DELETE | /alunos/{id} | Excluir aluno | 204 |

## Exemplo de requisição POST

```json
{
    "nome": "Aluno Teste",
    "email": "aluno@example.com",
    "idade": 25
}
```

## Como executar o projeto

### Pré-requisitos

- Java JDK 25
- MySQL Server
- Git
- Conexão com a internet para baixar as dependências

### 1. Clonar o repositório

```bash
git clone https://github.com/patrickcardoso-dev/spring-boot-school-management-api.git

cd spring-boot-school-management-api
```

### 2. Criar o banco de dados

```sql
CREATE DATABASE escola_spring;
```

As tabelas são gerenciadas pelo Hibernate.

### 3. Configurar a senha do banco de dados

No Windows PowerShell:

```powershell
$env:DB_PASSWORD="sua_senha_mysql"
```

No Linux ou macOS:

```bash
export DB_PASSWORD="sua_senha_mysql"
```

A configuração padrão utiliza o MySQL na porta 3306
com o usuário root, em ambiente de desenvolvimento local.

### 4. Executar a aplicação

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Linux ou macOS:

```bash
./mvnw spring-boot:run
```

### 5. Acessar a aplicação

Interface web:

http://localhost:8080

API REST:

http://localhost:8080/alunos

## Testes realizados

- Cadastro de alunos
- Listagem de registros
- Atualização de alunos
- Exclusão de alunos
- Comunicação entre frontend, backend e MySQL

## Melhorias futuras

- Autenticação com Spring Security e JWT
- Controle de permissões
- Ampliação dos testes automatizados
- Documentação com Swagger/OpenAPI
- Configuração para ambiente de produção

## Objetivo do projeto

Projeto educacional desenvolvido para aprofundar conhecimentos
em desenvolvimento backend Java, APIs REST, arquitetura em
camadas, persistência de dados e integração full stack.

A versão atual destina-se ao desenvolvimento local e não
possui autenticação ou autorização de usuários.

## Autor

Patrick Armando Cardoso

Estudante de Análise e Desenvolvimento de Sistemas — PUCPR

GitHub: https://github.com/patrickcardoso-dev