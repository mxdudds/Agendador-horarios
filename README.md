# Agendador de Horários

API REST básica para gerenciar agendamentos de um salão de beleza de pequeno porte.

## Funcionalidades
CRUD de agendamentos:
- Cadastrar um agendamento
- Buscar os agendamentos de um dia
- Alterar um agendamento
- Excluir um agendamento

## Dados do agendamento
Cliente, telefone do cliente, serviço, profissional,
data e hora do agendamento e data de inserção.

## Tecnologias
- Java 21
- Spring Boot 4
- Spring Web MVC e Spring Data JPA
- Banco de dados H2 (em memória)
- Lombok
- Maven

## Estrutura
- `controller`: recebe as requisições HTTP
- `services`: regras de negócio
- `infrastrutcture/entity`: modelo dos dados
- `infrastrutcture/repository`: acesso ao banco

## Como rodar
É preciso ter o JDK 21 instalado.

Pelo IntelliJ: abra o projeto, abra a classe
`AgendadorHorariosApplication` e clique em ▶.

Pelo terminal (Windows PowerShell): `.\mvnw.cmd spring-boot:run`

Com a aplicação rodando:
- API: `http://localhost:8080/agendamentos`
- Console do banco: `http://localhost:8080/h2-console`
  (JDBC URL `jdbc:h2:mem:agendamentos-db`, usuário `sa`, sem senha)
