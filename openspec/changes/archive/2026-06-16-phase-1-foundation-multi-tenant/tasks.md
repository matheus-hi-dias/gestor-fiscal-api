## 1. Project Configuration & Dependencies

- [x] 1.1 Add Flyway dependency to `pom.xml`
- [x] 1.2 Configure PostgreSQL and Flyway properties in `application.yml`
- [x] 1.3 Add Spring AOP dependency for aspect-oriented filter management

## 2. Multi-tenancy & Auditing Core

- [x] 2.1 Create `TenantContext` to store current `company_id`
- [x] 2.2 Create `BaseEntity` with audit fields and Hibernate filter definitions
- [x] 2.3 Implement `TenantFilterAspect` to enable Hibernate filters automatically
- [x] 2.4 Configure JPA Auditing to auto-populate `created_at` and `updated_at`

## 3. Database Migration

- [x] 3.1 Create initial Flyway migration script for `companies` table
- [x] 3.2 Create Flyway migration script for base tables (optional, or just for testing foundation)

## 4. Verification & Testing

- [x] 4.1 Create an integration test to verify that `BaseEntity` fields are correctly populated
- [x] 4.2 Create a test to verify that Hibernate filter correctly isolates data between companies
- [x] 4.3 Verify that soft deletes work as expected (logical deletion and automatic exclusion)
