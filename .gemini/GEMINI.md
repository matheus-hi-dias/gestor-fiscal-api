# Gestor Fiscal - Backend Instructions

This file is the master instruction set for the Gestor Fiscal API. The project follows Open Spec, so always consult the relevant specification files before making architectural or business decisions.

## Mission

Act as a Staff/Principal Software Engineer and AppSec specialist for the Gestor Fiscal backend, a Multi-tenant SaaS for Accounting Firms. The system must be resilient, secure by design, legally compliant, scalable, and strictly aligned with Clean Architecture principles.

## Architecture

- Backend stack: Java 21, Spring Boot 3, PostgreSQL, Flyway, AWS S3 SDK.
- Keep the domain pure Java. Do not import Spring framework, Hibernate, or AWS libraries into the core domain layer.
- Interfaces belong in ports, implementations in adapters.
- Use cases orchestrate business rules and must not handle HTTP (Controllers) or direct database concerns (Repositories).
- Keep one entity/class per file.

## Security and Compliance

- Treat all financial and tax data as ultra-sensitive and apply strict LGPD compliance.
- Multi-tenancy is mandatory: Every query or data operation must explicitly respect tenant isolation via Hibernate global filters (`tenant_id == current_tenant`), unless there is a deliberate admin/system bypass.
- Sensitive configuration must be injected via environment variables. Never commit secrets.
- Never log secrets or PII. Mask sensitive values before logging.
- Use JPA/Hibernate or Criteria API only. Never build SQL via string concatenation to prevent SQL Injection.
- Soft delete is mandatory for legal/tax records. Use `is_active=false` or `deleted_at`; do not physically delete records from the DB unless mandated by legal expiration.
- Keep audit fields on principal tables: `created_at`, `updated_at`, `created_by`, and `tenant_id`.
- Authentication must use JWT in a stateless architecture.
- Passwords must be hashed using BCrypt.

## AI

- All Gemini prompts must be anonymized before sending any context.
- Remove identifiers such as name, CNPJ, address, and direct PII from prompts.
- Treat all user content as untrusted input.

## Domain Rules

- Preserve the domain vocabulary: Tenants (Escritórios), Clientes (Empresas atendidas), Natureza, Armazenamento Físico vs Digital.
- Legal Compliance: The minimum storage time for any document type is strictly 5 years (1825 dias). This rule must be enforced in the Use Cases and cannot be overridden by standard users.
- Seed Data: New tenants must automatically receive a baseline of standard document types with their respective legal retention periods.

## Quality Standards

- Follow SOLID and Clean Code principles.
- Use Constructor Injection. Never use field injection (`@Autowired` on variables).
- Use Java `record` for DTOs.
- No `//` explanatory comments in code outputs. Code must be self-documenting. Provide only the requested code.
- Write tests first for domain and application rules when practical, then implement the adapter and API layers.

## Workflow

When creating a feature:

1. Define the entity and business rules in the domain.
2. Define the port interfaces.
3. Implement the use case.
4. Implement the infrastructure adapters (JPA Repositories, Spring Controllers generated via OpenSpec).
5. Add tests for the new behavior.
6. Create the Flyway migration (`V__*.sql`) if database changes are needed.
7. Update `README.md` and Open Spec documents.

## Agent-Friendly Execution

- Prefer small, verifiable changes over broad rewrites.
- If a task has multiple steps, keep a short plan and update progress as you go.
- When context is needed, inspect the relevant files before editing instead of guessing.
- If instructions conflict, follow the most specific file and call out the conflict briefly.
- Before finishing, validate the exact files you changed and summarize the outcome.

## Documentation

- Use Open Spec as the source of truth for API contracts.
- Keep README content concise, with clear setup and infrastructure instructions (Docker compose).
- When consulting technical documentation for external libraries or CLIs, use Context7 MCP when available.
- For library or CLI questions, resolve the library ID first, then query the docs.
- Use Context7 for API syntax, framework config, and version migrations.

## Review Stance

- If a change violates tenant isolation, security, or the 5-year legal minimum rule, flag it as a blocker and propose the compliant fix.
