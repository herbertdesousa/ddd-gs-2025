# Plataforma de Upskilling/Reskilling 2030 - Equilíbrio Vida-Trabalho

## 📋 Descrição do Problema

O futuro do trabalho exige requalificação contínua e equilíbrio entre vida pessoal e profissional. Com a automação e IA transformando carreiras, profissionais precisam de trilhas de aprendizagem focadas em competências do futuro (tecnológicas e humanas), enquanto mantêm sua saúde mental e produtividade sustentável.

## 💡 Solução Proposta

API RESTful para plataforma de Upskilling/Reskilling que permite:

- Cadastro e gerenciamento de usuários/colaboradores
- Criação e gestão de trilhas de aprendizagem personalizadas
- Foco em competências para carreiras de 2030+
- Conexão com ODS 4 (Educação de Qualidade), 8 (Trabalho Decente) e 10 (Redução de Desigualdades)

## 👥 Integrantes do Grupo

- RM 555701 | Herbert de Sousa Vilela
- RM 556476 | Gabriel Flora Carvalheiro

## 🚀 Tecnologias Utilizadas

- **Java**: 17
- **Spring Boot**: 3.2.0
- **Spring Data JPA**: Para persistência
- **Spring Security**: Autenticação Basic
- **Spring Validation**: Validação de dados
- **H2 Database**: Banco em memória
- **Springdoc OpenAPI**: 2.3.0 (Documentação Swagger)
- **Maven**: Gerenciamento de dependências

## 📁 Estrutura do Projeto (Arquitetura em Camadas)

```
src/main/java/br/com/fiap/upskilling/
├── UpskillApplication.java          # Classe principal
├── config/
│   ├── SecurityConfig.java          # Configuração Spring Security
│   └── SwaggerConfig.java           # Configuração Swagger
├── controller/                      # Camada de Apresentação
│   ├── UsuarioController.java       # Endpoints de Usuários
│   └── TrilhaController.java        # Endpoints de Trilhas
├── service/                         # Camada de Negócio
│   ├── UsuarioService.java          # Regras de negócio Usuários
│   └── TrilhaService.java           # Regras de negócio Trilhas
├── repository/                      # Camada de Dados
│   ├── UsuarioRepository.java       # Acesso a dados Usuários
│   └── TrilhaRepository.java        # Acesso a dados Trilhas
├── model/                           # Entidades
│   ├── Usuario.java                 # Entidade Usuário
│   └── Trilha.java                  # Entidade Trilha
├── dto/                             # Data Transfer Objects
│   ├── UsuarioDTO.java              # DTO para Usuário
│   └── TrilhaDTO.java               # DTO para Trilha
└── exception/                       # Tratamento de Exceções
    ├── ResourceNotFoundException.java
    └── GlobalExceptionHandler.java
```

## ⚙️ Pré-requisitos

- **JDK 17** ou superior instalado
- **Maven 3.9+** instalado
- IDE de sua preferência (IntelliJ IDEA, Eclipse, VS Code)

## 🔧 Como Executar o Projeto

### 1. Clone ou extraia o projeto

```bash
cd upskilling-platform
```

### 2. Compile o projeto

```bash
mvn clean install
```

### 3. Execute a aplicação

```bash
mvn spring-boot:run
```

**Ou usando o wrapper Maven:**

```bash
./mvnw spring-boot:run
```

**Windows:**

```bash
mvnw.cmd spring-boot:run
```

### 4. Acesse a aplicação

- **API Base**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **H2 Console**: http://localhost:8080/h2-console
  - **JDBC URL**: `jdbc:h2:mem:upskilling`
  - **Username**: `sa`
  - **Password**: (deixar em branco)

## 🗄️ Configuração do Banco de Dados

O projeto utiliza **H2 Database** em memória. As configurações estão em `application.properties`:

```properties
spring.datasource.url=jdbc:h2:mem:upskilling
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=create
```

### Criação automática das tabelas

As tabelas são criadas automaticamente pelo JPA/Hibernate ao iniciar a aplicação (`ddl-auto=create`).

**Estrutura das tabelas:**

- **usuarios**: id, nome, email, cargo, nivel_experiencia
- **trilhas**: id, titulo, descricao, carga_horaria, nivel, categoria

## 🔒 Segurança das APIs

A API utiliza **Spring Security** com autenticação **HTTP Basic**.

**Credenciais padrão:**

- **Username**: `admin`
- **Password**: `admin123`

**Todas as requisições (exceto Swagger e H2 Console) requerem autenticação.**

## 📡 Endpoints da API

### 🧑‍💼 Usuários (CRUD Completo)

#### 1. Criar Usuário

```http
POST /api/usuarios
Authorization: Basic admin:admin123
Content-Type: application/json

{
  "nome": "João Silva",
  "email": "joao@example.com",
  "cargo": "Desenvolvedor",
  "nivelExperiencia": "PLENO"
}
```

**Resposta**: 201 Created

#### 2. Listar Todos os Usuários

```http
GET /api/usuarios
Authorization: Basic admin:admin123
```

**Resposta**: 200 OK

#### 3. Buscar Usuário por ID

```http
GET /api/usuarios/{id}
Authorization: Basic admin:admin123
```

**Resposta**: 200 OK ou 404 Not Found

#### 4. Atualizar Usuário

```http
PUT /api/usuarios/{id}
Authorization: Basic admin:admin123
Content-Type: application/json

{
  "nome": "João Silva Junior",
  "email": "joao.silva@example.com",
  "cargo": "Desenvolvedor Senior",
  "nivelExperiencia": "SENIOR"
}
```

**Resposta**: 200 OK

#### 5. Deletar Usuário

```http
DELETE /api/usuarios/{id}
Authorization: Basic admin:admin123
```

**Resposta**: 204 No Content

---

### 📚 Trilhas (CRUD Completo)

#### 1. Criar Trilha

```http
POST /api/trilhas
Authorization: Basic admin:admin123
Content-Type: application/json

{
  "titulo": "Inteligência Artificial para Iniciantes",
  "descricao": "Aprenda os fundamentos de IA e Machine Learning",
  "cargaHoraria": 40,
  "nivel": "INICIANTE",
  "categoria": "TECNOLOGIA"
}
```

**Resposta**: 201 Created

#### 2. Listar Todas as Trilhas

```http
GET /api/trilhas
Authorization: Basic admin:admin123
```

**Resposta**: 200 OK

#### 3. Buscar Trilha por ID

```http
GET /api/trilhas/{id}
Authorization: Basic admin:admin123
```

**Resposta**: 200 OK ou 404 Not Found

#### 4. Atualizar Trilha

```http
PUT /api/trilhas/{id}
Authorization: Basic admin:admin123
Content-Type: application/json

{
  "titulo": "IA Avançada",
  "descricao": "Deep Learning e Redes Neurais",
  "cargaHoraria": 60,
  "nivel": "AVANCADO",
  "categoria": "TECNOLOGIA"
}
```

**Resposta**: 200 OK

#### 5. Deletar Trilha

```http
DELETE /api/trilhas/{id}
Authorization: Basic admin:admin123
```

**Resposta**: 204 No Content

## 🧪 Testando com cURL

### Criar Usuário:

```bash
curl -X POST http://localhost:8080/api/usuarios \
  -u admin:admin123 \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Maria Santos",
    "email": "maria@example.com",
    "cargo": "Analista de Dados",
    "nivelExperiencia": "JUNIOR"
  }'
```

### Listar Usuários:

```bash
curl -X GET http://localhost:8080/api/usuarios -u admin:admin123
```

### Criar Trilha:

```bash
curl -X POST http://localhost:8080/api/trilhas \
  -u admin:admin123 \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Análise de Dados com Python",
    "descricao": "Domine Python para análise de dados",
    "cargaHoraria": 50,
    "nivel": "INTERMEDIARIO",
    "categoria": "TECNOLOGIA"
  }'
```

### Buscar por ID:

```bash
curl -X GET http://localhost:8080/api/usuarios/1 -u admin:admin123
```

### Atualizar:

```bash
curl -X PUT http://localhost:8080/api/usuarios/1 \
  -u admin:admin123 \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Maria Santos Silva",
    "email": "maria.santos@example.com",
    "cargo": "Analista Senior",
    "nivelExperiencia": "SENIOR"
  }'
```

### Deletar:

```bash
curl -X DELETE http://localhost:8080/api/usuarios/1 -u admin:admin123
```

## 🧪 Testando com Postman/Insomnia

1. Configure a **autenticação Basic Auth**:

   - Username: `admin`
   - Password: `admin123`

2. Importe os endpoints do Swagger ou crie manualmente

3. Teste os 5 endpoints de cada recurso (POST, GET all, GET by id, PUT, DELETE)

## ✅ Validações Implementadas

### Usuário:

- **Nome**: obrigatório, entre 3 e 100 caracteres
- **Email**: obrigatório, formato válido, único
- **Cargo**: obrigatório
- **Nível de Experiência**: obrigatório

### Trilha:

- **Título**: obrigatório, entre 5 e 200 caracteres
- **Descrição**: obrigatória
- **Carga Horária**: obrigatória, mínimo 1 hora
- **Nível**: obrigatório (INICIANTE, INTERMEDIARIO, AVANCADO, ESPECIALISTA)
- **Categoria**: obrigatória (TECNOLOGIA, LIDERANCA, SOFT_SKILLS, etc)

## 📊 Status HTTP Retornados

- `200 OK`: Requisição bem-sucedida (GET, PUT)
- `201 Created`: Recurso criado com sucesso (POST)
- `204 No Content`: Recurso deletado com sucesso (DELETE)
- `400 Bad Request`: Erro de validação nos dados
- `404 Not Found`: Recurso não encontrado
- `500 Internal Server Error`: Erro interno do servidor

## 🎯 Conexão com o Tema "O Futuro do Trabalho"

### Reskilling e Upskilling:

- Trilhas personalizadas para requalificação profissional
- Foco em competências do futuro (IA, dados, automação)

### Educação Contínua:

- Sistema de trilhas de aprendizagem
- Gestão de progresso e desenvolvimento

### Preparação para 2030+:

- Competências tecnológicas e humanas
- Equilíbrio vida-trabalho e bem-estar

### Conexão com ODS:

- **ODS 4**: Educação de qualidade e aprendizagem contínua
- **ODS 8**: Trabalho decente e crescimento econômico
- **ODS 10**: Redução das desigualdades no acesso à educação

## 🔄 Próximos Passos (Melhorias Futuras)

- [ ] Adicionar relacionamento ManyToMany entre Usuários e Trilhas (Inscrições)
- [ ] Implementar acompanhamento de progresso nas trilhas
- [ ] Adicionar sistema de gamificação (pontos, badges)
- [ ] Integrar com calendário para sugestões de pausas e equilíbrio
- [ ] Implementar recomendação de trilhas baseada em IA
- [ ] Adicionar métricas de bem-estar e produtividade
- [ ] Migrar para banco de dados PostgreSQL/MySQL em produção
