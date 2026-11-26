# Roteiro da apresentação

Duração sugerida: **6 a 7 minutos**. Mostre a árvore do projeto no IntelliJ e, ao final, faça uma demonstração breve no Postman.

## Antes de gravar

- Abra o projeto no IntelliJ e deixe a aplicação iniciada.
- Abra o Postman com as requisições de login e consulta preparadas.
- Use uma categoria e uma tarefa que já existam no banco.
- Não deixe a senha do PostgreSQL, a senha de login ou o token JWT visíveis na gravação.
- Feche notificações e outros aplicativos que possam mostrar dados pessoais.

## Roteiro com falas

### 0:00–0:35 — Apresentação do tema

> Olá, meu projeto é uma API REST para organizar tarefas por categorias. Escolhi esse tema porque permite cadastrar tarefas, relacioná-las com categorias e consultar os dados por filtros. A API foi desenvolvida com Java, Spring Boot e PostgreSQL.

### 0:35–1:15 — Organização em camadas

Mostre a árvore de `src/main/java`.

> O projeto está dividido em camadas. O Controller recebe as requisições HTTP. O Service concentra as regras do sistema. O Repository acessa o banco usando Spring Data JPA. Model contém as entidades persistidas, e DTOs definem os dados que entram e saem da API.

### 1:15–2:00 — Entidades e relacionamento

Abra `model/Tarefa.java` e `model/Categoria.java`.

> Tarefa e Categoria são entidades JPA. Cada tarefa pertence a uma categoria, usando ManyToOne. Uma categoria pode ter várias tarefas, usando OneToMany. Assim, o relacionamento um para muitos fica persistido no banco.

### 2:00–2:40 — DTOs

Abra `dtos/TarefaRequest.java` e `dtos/TarefaResponse.java`.

> As rotas não recebem nem devolvem diretamente as entidades do banco. O request é um record com os dados necessários para criar ou atualizar uma tarefa. O response é outro record, usado para devolver os dados da tarefa e o nome da categoria.

### 2:40–3:45 — Repository e Service

Abra `repository/TarefaRepository.java` e `service/TarefaService.java`.

> O TarefaRepository estende JpaRepository, que já oferece operações comuns de persistência. O TarefaService usa esse repositório e concentra ações como criar, buscar, atualizar, excluir e filtrar tarefas. Também verifica se a categoria informada existe.

### 3:45–4:30 — Controller e filtros

Abra `controller/TarefaController.java`.

> O Controller mapeia as operações HTTP para os métodos do Service. Além do CRUD, temos um filtro pela categoria no caminho da URL e outro filtro que aceita título e situação da tarefa como parâmetros de consulta.

### 4:30–5:15 — Login e autorização

Abra `controller/AuthController.java`, `service/AuthService.java` e, brevemente, `config/SecurityConfig.java`.

> O login verifica o usuário e a senha e retorna um token JWT. As rotas de tarefas e categorias exigem autenticação. O perfil ADMIN pode excluir registros; ADMIN e COMUM podem usar as demais operações protegidas.

### 5:15–6:30 — Demonstração no Postman

1. Mostre `POST /auth/login` sem deixar senha ou resposta com token legíveis na gravação. Informe que o login retorna um JWT.
2. Mostre `GET /tarefas` usando a autorização Bearer Token e a resposta recebida.
3. Se houver tempo, mostre `GET /tarefas/filtro` com `titulo` e `concluida` como query params.

> No Postman, fiz o login e usei o token retornado para acessar uma rota protegida. A resposta confirma que a autenticação está funcionando. Também temos filtros para consultar tarefas.

### 6:30–6:50 — Encerramento

> Com isso, a API demonstra persistência com JPA, separação em camadas, DTOs, CRUD, relacionamento um para muitos, consultas filtradas e controle de acesso por perfil. Obrigado.

## Conferência final

- O vídeo tem menos de 8 minutos.
- A janela mostra o IntelliJ e o Postman, sem dados pessoais ou credenciais.
- O link público do repositório está incluído na entrega: https://github.com/matheusheberle/organizador-tarefas-api
