# 🗳️ Voting System API

Sistema de votação com enquetes, opções e controle de um voto por usuário.

## 📋 Sobre o Projeto

API para criar enquetes e coletar votos. Cada usuário só pode votar uma vez por enquete (controlado por IP ou ID de usuário). Exibe resultados em tempo real com percentual de votos por opção.

## ✨ Funcionalidades

- ✅ Criar enquete com múltiplas opções
- ✅ Abrir e fechar votação
- ✅ Votar em uma opção
- ✅ Validação: um voto por usuário por enquete
- ✅ Resultados em tempo real (total e percentual por opção)
- ✅ Listar enquetes abertas
- ✅ Histórico de votos

## 🔗 Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| GET/POST | `/api/polls` | Listar / Criar enquete |
| GET | `/api/polls/{id}` | Detalhes e resultados |
| POST | `/api/polls/{id}/vote` | Registrar voto |
| PATCH | `/api/polls/{id}/close` | Encerrar enquete |
| GET | `/api/polls/open` | Enquetes abertas |

## 🛠️ Tecnologias

- Java 17 · Spring Boot 3.2 · PostgreSQL · Maven · Lombok
