# EventIF - Sistema de Gestão de Eventos Acadêmicos

## Sobre o projeto

O EventIF é um sistema web desenvolvido para facilitar o gerenciamento de eventos acadêmicos do Instituto Federal do Ceará (IFCE).

A plataforma permite cadastrar eventos, organizar atividades, gerenciar inscrições, controlar presença e emitir certificados.

## Tecnologias utilizadas

- Java 21
- Spring Boot 3
- Spring MVC
- Thymeleaf
- Spring Data JPA
- Hibernate
- Spring Security 6
- PostgreSQL
- Maven
- HTML e CSS

## Funcionalidades

### Visitantes
- Visualizar eventos publicados.
- Consultar detalhes dos eventos.
- Realizar cadastro e login.

### Participantes
- Inscrever-se em eventos.
- Cancelar inscrições.
- Consultar minhas inscrições.
- Consultar certificados disponíveis.

### Organizadores
- Cadastrar e editar eventos.
- Publicar e encerrar eventos.
- Gerenciar atividades.
- Consultar participantes.
- Registrar presença.

### Administradores
- Gerenciar categorias.
- Visualizar usuários cadastrados.
- Conceder perfil de organizador.

## Banco de dados

O sistema utiliza PostgreSQL para armazenar os dados.

As principais entidades são:

- Usuario
- Perfil
- Categoria
- Evento
- Atividade
- Inscricao

## Como executar o projeto

1. Instale o Java 21.
2. Instale o PostgreSQL.
3. Crie um banco de dados chamado `eventif`.
4. Configure as variáveis de ambiente DB_URL, DB_USERNAME e DB_PASSWORD para conectar ao PostgreSQL. Por padrão, o sistema utiliza jdbc:postgresql://localhost:5432/eventif e o usuário postgres. A senha deve ser informada na variável DB_PASSWORD.
5. Abra o projeto no Eclipse ou em outra IDE compatível com Maven.
6. Execute a classe `EventifApplication.java`.
7. Acesse no navegador:

http://localhost:8080

## Estrutura do projeto

O projeto utiliza arquitetura em camadas:

- model: entidades do sistema.
- repository: acesso ao banco de dados.
- service: regras de negócio.
- controller: controle das requisições.
- templates: páginas HTML com Thymeleaf.

## Desenvolvido para fins acadêmicos

Projeto desenvolvido como atividade acadêmica do Instituto Federal do Ceará (IFCE).