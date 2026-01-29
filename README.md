# 📱 Mini Rede Social - API REST

Uma aplicação backend de rede social desenvolvida em **Java** com **Spring Boot**, oferecendo funcionalidades completas de gerenciamento de usuários, postagens, comentários e relacionamentos de seguidores.

---

## 🎯 Funcionalidades

- ✅ **Autenticação e Autorização** - Sistema JWT seguro
- ✅ **Gerenciamento de Usuários** - Cadastro, login, atualização de perfil
- ✅ **Postagens** - Criar, visualizar, atualizar e deletar postagens
- ✅ **Comentários** - Comentar em postagens, editar e remover comentários
- ✅ **Seguidores/Seguindo** - Sistema de relacionamento entre usuários
- ✅ **Roles e Segurança** - Controle de acesso baseado em funções

---

## 🛠 Tecnologias Utilizadas

| Tecnologia | Versão | Descrição |
|-----------|--------|-----------|
| **Java** | 21 | Linguagem de programação |
| **Spring Boot** | 3.5.7 | Framework para aplicações web |
| **Spring Security** | Latest | Autenticação e autorização |
| **Spring Data JPA** | Latest | Persistência de dados |
| **MariaDB** | Latest | Banco de dados relacional |
| **JWT (Auth0)** | 4.5.0 | Geração e validação de tokens |
| **Lombok** | Latest | Redução de código boilerplate |
| **Maven** | Latest | Gerenciador de dependências |

---

## 🚀 Como Executar

### Pré-requisitos

- **Java 21** ou superior
- **Maven 3.8+**
- **MariaDB** instalado e em execução
- **.env** arquivo configurado (opcional)

### Passos para Executar

1. **Clone ou abra o projeto**
   ```bash
   cd c:\Users\Usuario\Desktop\projetos\rede_social
   ```

2. **Configure o banco de dados**
   
   Certifique-se de que o MariaDB está rodando e crie um banco de dados:
   ```sql
   CREATE DATABASE rede_social;
   ```

3. **Configure as variáveis de ambiente** (se necessário)
   
   Atualize o arquivo `application.properties`:
   ```properties
   spring.datasource.url=jdbc:mariadb://localhost:3306/rede_social
   spring.datasource.username=seu_usuario
   spring.datasource.password=sua_senha
   api.security.token.secreta=sua_chave_secreta
   ```

4. **Compile o projeto**
   ```bash
   mvn clean install
   ```

5. **Execute a aplicação**
   ```bash
   mvn spring-boot:run
   ```

   A aplicação estará disponível em: `http://localhost:8080`

---

## 📝 Endpoints da API

### Autenticação

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/auth/cadastro` | Registrar novo usuário |
| POST | `/auth/login` | Fazer login |

### Usuários

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/users/:id` | Obter dados do usuário |
| PUT | `/users/:id` | Atualizar dados do usuário |
| GET | `/users/:id/profile` | Obter perfil público |

### Postagens

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/posts` | Listar todas as postagens |
| POST | `/posts` | Criar nova postagem |
| PUT | `/posts/:id` | Atualizar postagem |
| DELETE | `/posts/:id` | Deletar postagem |

### Comentários

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/posts/:id/comments` | Listar comentários |
| POST | `/posts/:id/comments` | Criar comentário |
| PUT | `/comments/:id` | Atualizar comentário |
| DELETE | `/comments/:id` | Deletar comentário |

### Seguidores

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/users/:id/follow` | Seguir usuário |
| DELETE | `/users/:id/follow` | Deixar de seguir |
| GET | `/users/:id/followers` | Listar seguidores |
| GET | `/users/:id/following` | Listar seguindo |

---

## 🔐 Segurança

- **JWT Token-Based Authentication**: Tokens JWT são usados para autenticar requisições
- **Spring Security**: Configurações de segurança e filtros customizados
- **CORS Configuration**: Configuração de CORS para requisições cross-origin
- **Password Encryption**: Senhas são criptografadas de forma segura

---

## 📊 Modelo de Dados

### Usuario
- `id` - Identificador único
- `nome` - Nome do usuário
- `email` - Email único
- `senha` - Senha criptografada
- `dataCriacao` - Data de criação
- `role` - Função do usuário (ADMIN, USER)

### Post
- `id` - Identificador único
- `titulo` - Título da postagem
- `conteudo` - Conteúdo da postagem
- `usuarioId` - ID do autor
- `dataCriacao` - Data de criação
- `dataAtualizacao` - Data de última atualização

### Comment
- `id` - Identificador único
- `conteudo` - Texto do comentário
- `postId` - ID da postagem
- `usuarioId` - ID do comentarista
- `dataCriacao` - Data de criação

### Followers
- `usuarioId` - ID do usuário seguidor
- `seguidoId` - ID do usuário sendo seguido

---

## 🐛 Troubleshooting

### Erro de conexão com MariaDB
```
Verifique se o MariaDB está rodando na porta 3306
Confirme as credenciais em application.properties
```

### Erro de Token inválido
```
Verifique se a chave secreta em api.security.token.secreta está correta
Garanta que o token não expirou
```

### Porta já em uso
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"
```

---

## 📚 Referências e Recursos

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Security](https://spring.io/projects/spring-security)
- [JWT Introduction](https://jwt.io/)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [MariaDB Documentation](https://mariadb.com/kb/en/)

---

## 📄 Licença

Este projeto é fornecido como está para fins educacionais.

---

## 👨‍💻 Autor

Projeto de Rede Social - Desenvolvido com Spring Boot 3.5.7

**Data de Criação**: 2025

---

## 💬 Contato e Suporte

Para dúvidas ou contribuições, entre em contato através dos canais disponíveis.

