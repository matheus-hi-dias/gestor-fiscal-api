## Context

The project is a multi-tenant SaaS for fiscal management. Each office (company) must have its data strictly isolated. We are at the foundation stage, setting up the base architectural patterns for persistence.

## Goals / Non-Goals

**Goals:**
- Automate database schema migrations.
- Establish a uniform entity structure for multi-tenancy and auditing.
- Implement transparent query filtering by `company_id`.
- Support logical deletion (soft deletes) natively.

**Non-Goals:**
- Authentication and JWT implementation (Fase 2).
- Dynamic tenant schema creation (we use a single database with `company_id` discriminator).
- UI implementation.

## Decisions

### 1. Database Migration: Flyway
Flyway will be used to manage PostgreSQL schemas. Migrations will be stored in `src/main/resources/db/migration`.
- **Rationale**: Industry standard for Spring Boot, supports repeatable and versioned migrations.

### 2. Base Entity Model
All multi-tenant entities will inherit from `BaseEntity`.
- **Structure**:
    - `id`: UUID (Primary Key)
    - `company_id`: UUID (Tenant ID)
    - `created_at`: Timestamp
    - `updated_at`: Timestamp
    - `deleted_at`: Timestamp (Nullable)
- **Rationale**: Consolidates common fields and facilitates global filtering.

### 3. Transparent Multi-tenancy with Hibernate Filters
Use Hibernate's `@Filter` and `@FilterDef`.
- **Implementation**: Define a filter named `tenantFilter` on `BaseEntity`.
- **Activation**: Create a `TenantContext` to hold the current `company_id` and an `Aspect` to enable the filter on the Hibernate session before repository operations.
- **Rationale**: Avoids manual `where company_id = ?` in every repository method, reducing the risk of data leakage.

### 4. Soft Delete Implementation
Use `@SQLDelete` and `@Where` annotations on entities.
- **Implementation**: `@SQLDelete(sql = "UPDATE ... SET deleted_at = NOW() WHERE id = ?")` and `@Where(clause = "deleted_at IS NULL")`.
- **Rationale**: Standard Hibernate approach for soft deletes.

## Risks / Trade-offs

- **[Risk] Forgot to enable filter** → [Mitigation] Implement a base repository or aspect that enforces filter activation.
- **[Risk] Direct SQL queries bypass filters** → [Mitigation] Establish a policy to use JPA/QueryDSL as the primary data access method; strictly review any native SQL.
- **[Trade-off] Performance overhead** → Using global filters and soft deletes adds a small overhead to all queries, but it's acceptable for the security and audit benefits.
