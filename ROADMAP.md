# ROADMAP: Backend SaaS (Java)

Este roadmap define as etapas de construção da API corporativa, garantindo segurança, isolamento de dados entre escritórios (multi-tenant) e conformidade legal automática.

## Stack Tecnológica Definida

- **Linguagem/Framework:** Java 21, Spring Boot 3
- **Segurança:** Spring Security, JWT (JSON Web Tokens)
- **Banco de Dados:** PostgreSQL
- **Migrações de Banco:** Flyway ou Liquibase
- **Armazenamento:** AWS S3 SDK (para documentos digitais)
- **Documentação/Contrato:** OpenSpec / OpenAPI 3.0

## Fases de Desenvolvimento

### Fase 1: Fundação e Arquitetura Multi-tenant

- [ ] Inicialização do projeto Spring Boot com dependências essenciais.
- [ ] Configuração do Flyway para versionamento seguro do banco de dados.
- [ ] Modelagem com a coluna `tenant_id` em todas as tabelas de negócio.
- [ ] Implementação de filtros globais no Hibernate para injetar automaticamente o `tenant_id` nas queries.

### Fase 2: Segurança e Autenticação

- [ ] Configuração do Spring Security Stateless.
- [ ] Implementação da geração e validação de tokens JWT.
- [ ] Criação do endpoint de Login (`/auth/login`).
- [ ] Interceptadores para extrair o `tenant_id` do JWT.
- [ ] Controle de acesso baseado em Roles (Sócio, Funcionária, Admin).

### Fase 3: Core do Sistema e Conformidade (OpenSpec)

- [ ] Definição dos contratos YAML no OpenSpec.
- [ ] Geração das interfaces dos Controllers.
- [ ] CRUD de **Escritórios (Tenants)**.
- [ ] **Rotina de Seed:** Script de onboarding populando Tipos de Documentos padrão.
- [ ] CRUD de **Tipos de Documentos**.
- [ ] **Trava de Conformidade Legal:** Validação de backend bloqueando tempos de armazenamento inferiores a 5 anos (1825 dias).
- [ ] CRUD de **Usuários** e **Clientes do Escritório**.

### Fase 4: Gestão de Documentos e Integração AWS S3

- [ ] Configuração do AWS SDK.
- [ ] Rotas para upload de arquivos (Presigned URLs).
- [ ] Modelagem de **Documentos** (metadados e link S3).
- [ ] Rotas para download e exclusão lógica no S3.

### Fase 5: Módulo SaaS e Relatórios

- [ ] Integração de gateway de pagamento para assinaturas.
- [ ] Lógica de bloqueio por inadimplência.
- [ ] Endpoints para geração de relatórios gerenciais (PDF/Excel).
