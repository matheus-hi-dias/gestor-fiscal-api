## Why

The application needs a solid foundation for its multi-tenant architecture to ensure data isolation between different accounting firms (companies). Implementing Flyway and global Hibernate filters early avoids security risks and technical debt associated with manual tenant filtering and unversioned database schemas.

## What Changes

- **Flyway Integration**: Add and configure Flyway for database migrations.
- **Database Conventions**: Define standard columns for all tables (`id`, `company_id`, `created_at`, `updated_at`, `deleted_at`).
- **Soft Deletes**: Implement a mechanism for logical deletion across the system.
- **Global Multi-tenancy Filter**: Configure Hibernate to automatically filter queries by `company_id` to prevent cross-tenant data leakage.

## Capabilities

### New Capabilities
- `multi-tenant-foundation`: Core multi-tenancy support, database versioning, and base entity auditing/isolation.

### Modified Capabilities
<!-- None -->

## Impact

- **Database**: PostgreSQL schema will be managed by Flyway.
- **Entities**: All JPA entities will need to inherit from a base class or implement specific interfaces/annotations for multi-tenancy and auditing.
- **Persistence Layer**: Repository queries will be automatically scoped to the current tenant.
