# ROADMAP: Backend SaaS (Java)

Este roadmap define as etapas de construção da API corporativa, garantindo segurança, isolamento de dados entre escritórios (multi-tenant) e conformidade legal automática.

## Stack Tecnológica Definida

- **Linguagem/Framework:** Java 21, Spring Boot 3
- **Segurança:** Spring Security, JWT (JSON Web Tokens)
- **Banco de Dados:** PostgreSQL
- **Migrações de Banco:** Flyway ou Liquibase
- **Armazenamento:** AWS S3 SDK
- **Documentação/Contrato:** OpenSpec / OpenAPI 3.0

## Fases de Desenvolvimento

### Fase 1: Fundação e Arquitetura Multi-tenant

- [x] Inicialização do projeto Spring Boot com dependências essenciais.
- [ ] Configuração do Flyway para versionamento seguro do banco de dados e auditoria contínua (Soft Deletes e timestamps).
- [ ] Modelagem das tabelas com a coluna `company_id` (`tenant_id`).
- [ ] Implementação de filtros globais no Hibernate para injeção automática de `company_id` nas queries.

### Fase 2: Segurança, RBAC e Autenticação

- [ ] Configuração do Spring Security Stateless e geração de tokens JWT.
- [ ] Criação do endpoint de Login (`/auth/login`).
- [ ] Interceptadores para extrair o `company_id` do JWT.
- [ ] CRUD de **Permissions**, **Roles** e tabelas associativas (`role_permissions`, `user_permissions`).
- [ ] Controle de acesso granular baseado nas permissões (Role-Based Access Control).

### Fase 3: Core do Sistema, Clientes e Conformidade

- [ ] Definição dos contratos YAML no OpenSpec.
- [ ] Geração das interfaces dos Controllers.
- [ ] CRUD de **Companies (Tenants)** e rotina de Seed (popular Tipos de Documentos padrão).
- [ ] CRUD de **Usuários** e registro de trilha de auditoria (`created_by`).
- [ ] CRUD de **Clientes (Clients)** atendidos pelo escritório.
- [ ] CRUD de **Tipos de Documentos (document_types)** com trava de validação no backend (bloqueio para `retention_years` inferior a 5).
- [ ] CRUD de **Naturezas (document_natures)** e **Localidades Físicas (document_locations)**.

### Fase 4: Gestão de Documentos e Integração AWS S3

- [ ] Configuração do AWS SDK.
- [ ] Rotas para upload de arquivos (Presigned URLs) no Amazon S3.
- [ ] Modelagem da entidade **Documents** agregando os metadados relacionais (tipo, natureza, cliente, localização física e URL digital).
- [ ] Rotas para download e exclusão lógica no S3.

### Fase 5: Módulo SaaS e Relatórios

- [ ] Integração de gateway de pagamento para gerenciamento do campo `status` da tabela `companies`.
- [ ] Lógica de bloqueio total de recursos por inadimplência.
- [ ] Endpoints para geração de relatórios gerenciais sobre o volume de armazenamento e expiração legal de documentos.