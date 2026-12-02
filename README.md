# Biblioteca CloudTech Solutions

API REST em Java 21 + Spring Boot para gerenciar o acervo de livros de uma biblioteca.

## Endpoints
| Método | Endpoint | Funcionalidade | Retorno |
|---|---|---|---|
| GET | `/` | Mensagem de boas-vindas | 200 |
| GET | `/livros` | Lista todos os livros | 200 |
| GET | `/livros/{id}` | Consulta livro pelo ID | 200 / 404 |
| POST | `/livros/cadastrar` | Cadastra novo livro | 201 |
| PUT | `/livros/alterar/{id}` | Atualiza um livro | 200 / 404 |
| GET | `/documentacao` | Lista os endpoints | 200 |

Atributos do livro: `id`, `titulo`, `autor`, `editora`, `ano`, `categoria`, `status` (Disponível ou Emprestado).

## Como executar
```bash
mvn spring-boot:run     # http://localhost:8080
mvn clean verify        # compila + testes JUnit 5/MockMvc + gera target/app.jar
java -jar target/app.jar
```

## DevOps
Git/GitHub (`main`, `develop`, `feature/*`), CI com GitHub Actions (`.github/workflows/pipeline.yml`) e deploy na Railway.
