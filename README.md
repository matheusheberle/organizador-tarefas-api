# Organizador de Tarefas API

API REST didática para cadastrar categorias e tarefas, usando Spring Boot, Java 17, Spring Data JPA e PostgreSQL.

## Configuração local

1. Copie `src/main/resources/application-example.properties` para `src/main/resources/application.properties`.
2. Preencha a senha local do PostgreSQL nesse arquivo. Não publique esse arquivo no GitHub.
3. Use o banco `organizador_tarefas` no PostgreSQL.

O Hibernate cria ou atualiza as tabelas com `ddl-auto=update`.

## Fluxo de camadas

- Controller recebe a requisição e devolve o status e o JSON.
- Service aplica as regras de negócio.
- Repository consulta ou grava com JPA.
- Model representa as entidades do banco.
- DTO define os dados que entram e saem da API.

## Autenticação

`POST /auth/registro` cria usuários. O primeiro recebe o perfil `ADMIN`; os seguintes recebem `COMUM`.
`POST /auth/login` devolve um token JWT para usar no cabeçalho `Authorization: Bearer <token>`.
As rotas de categorias e tarefas exigem login. Exclusões exigem perfil `ADMIN`.

## Endpoints principais

| Método | Rota | Ação |
|---|---|---|
| POST | `/auth/registro` | Registrar usuário |
| POST | `/auth/login` | Entrar e receber JWT |
| GET | `/categorias` | Listar categorias |
| POST | `/categorias` | Criar categoria |
| GET | `/categorias/{id}` | Buscar categoria |
| PUT | `/categorias/{id}` | Atualizar categoria |
| DELETE | `/categorias/{id}` | Excluir categoria (ADMIN) |
| GET | `/tarefas` | Listar tarefas |
| POST | `/tarefas` | Criar tarefa |
| GET | `/tarefas/{id}` | Buscar tarefa |
| PUT | `/tarefas/{id}` | Atualizar tarefa |
| DELETE | `/tarefas/{id}` | Excluir tarefa (ADMIN) |
| GET | `/tarefas/categoria/{categoriaId}` | Filtrar pelo caminho |
| GET | `/tarefas/filtro?titulo=...&concluida=...` | Filtrar por parâmetros |
