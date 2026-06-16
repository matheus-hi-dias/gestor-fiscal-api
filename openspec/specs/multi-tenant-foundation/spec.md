# Multi-tenant Foundation

## Purpose
This specification defines the foundational requirements for multi-tenancy in the Gestor Fiscal API, including database versioning, data isolation, audit fields, and soft deletes.

## Requirements

### Requirement: Database Versioning
The system SHALL use Flyway to manage all database schema changes.

#### Scenario: Migration execution
- **WHEN** the application starts up
- **THEN** Flyway executes any pending migration scripts in chronological order

### Requirement: Multi-tenant Data Isolation
The system SHALL enforce data isolation such that users can only access data belonging to their `company_id` (tenant).

#### Scenario: Global query filtering
- **WHEN** a repository query is executed
- **THEN** the system automatically appends a filter for the current `company_id` to the SQL query

### Requirement: Standard Audit Fields
All persistent entities SHALL include `created_at` and `updated_at` timestamps.

#### Scenario: Automatic timestamp update
- **WHEN** an entity is created or updated
- **THEN** the system automatically populates or updates the respective timestamp fields

### Requirement: Soft Deletes
The system SHALL support soft deletes for all multi-tenant entities by using a `deleted_at` column.

#### Scenario: Logical deletion
- **WHEN** a delete operation is performed on an entity
- **THEN** the system updates the `deleted_at` field instead of removing the record from the database

#### Scenario: Exclusion of deleted records
- **WHEN** records are queried
- **THEN** records with a non-null `deleted_at` value are excluded by default
