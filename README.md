# Voting System API

Sistema de enquetes e votação com controle de um voto por votante, contagem de votos em tempo real e resultados por enquete.

## Tecnologias
Java 17 · Spring Boot 3.2 · Spring Data JPA · PostgreSQL · Maven · Swagger/OpenAPI

## Funcionalidades
- Criação de enquetes com múltiplas opções
- Votação com constraint de um voto por votante (UniqueConstraint no banco)
- Contagem de votos em tempo real por opção
- Enquetes ativas e encerradas
- Resultados detalhados por enquete

## Como Executar
```bash
mvn spring-boot:run
# Acesse: http://localhost:8097/swagger-ui.html
```
**Patryck Martins Langsdorff** — Java Back End Developer Junior | [LinkedIn](https://www.linkedin.com/in/patryck-martins-langsdorff)
