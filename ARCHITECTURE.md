# Arquitetura de Dados - Gestor Fiscal SaaS

Este documento descreve a modelagem de dados e os relacionamentos do banco de dados relacional (PostgreSQL) da aplicação. A arquitetura segue o modelo Multi-tenant, garantindo o isolamento de dados por empresa (escritório contábil) através da coluna `company_id`.

## Diagrama Entidade-Relacionamento (ERD)

```mermaid
erDiagram
    companies ||--o{ users : ""
    companies ||--o{ clients : ""
    companies ||--o{ roles : ""
    companies ||--o{ document_types : ""
    companies ||--o{ document_natures : ""
    companies ||--o{ document_locations : ""
    companies ||--o{ documents : ""
    users ||--o{ clients : ""
    users ||--o{ roles : ""
    users ||--o{ user_permissions : ""
    users ||--o{ role_permissions : ""
    users ||--o{ document_natures : ""
    users ||--o{ document_types : ""
    users ||--o{ document_locations : ""
    users ||--o{ documents : ""
    roles ||--o{ users : ""
    roles ||--o{ role_permissions : ""
    permissions ||--o{ user_permissions : ""
    permissions ||--o{ role_permissions : ""
    clients ||--o{ documents : ""
    document_types ||--o{ documents : ""
    document_natures ||--o{ documents : ""
    document_locations ||--o{ documents : ""

    companies {
        uuid id PK
        blob logo
        varchar name
        varchar status
        timestamp created_at
        timestamp updated_at
        timestamp deleted_at
    }

    users {
        uuid id PK
        varchar name
        varchar username
        varchar email
        text password
        timestamp last_session
        timestamp created_at
        timestamp updated_at
        timestamp deleted_at
        uuid role_id FK
        uuid company_id FK
    }

    clients {
        uuid id PK
        uuid company_id FK
        varchar name
        varchar document_number
        timestamp created_at
        timestamp updated_at
        timestamp deleted_at
        uuid created_by FK
    }

    roles {
        uuid id PK
        varchar name
        timestamp created_at
        timestamp updated_at
        timestamp deleted_at
        uuid company_id FK
        uuid created_by FK
    }

    permissions {
        uuid id PK
        varchar name
        timestamp created_at
        timestamp updated_at
        timestamp deleted_at
    }

    user_permissions {
        uuid id PK
        uuid user_id FK
        uuid permission_id FK
        timestamp created_at
        timestamp updated_at
        timestamp deleted_at
        uuid created_by FK
    }

    role_permissions {
        uuid id PK
        uuid role_id FK
        uuid permission_id FK
        timestamp created_at
        timestamp updated_at
        timestamp deleted_at
        uuid created_by FK
    }

    document_types {
        uuid id PK
        varchar name
        int retention_years
        uuid company_id FK
        timestamp created_at
        timestamp updated_at
        timestamp deleted_at
        uuid created_by FK
    }

    document_natures {
        uuid id PK
        varchar name
        uuid company_id FK
        timestamp created_at
        timestamp updated_at
        timestamp deleted_at
        uuid created_by FK
    }

    document_locations {
        uuid id PK
        varchar physical_location
        uuid company_id FK
        timestamp created_at
        timestamp updated_at
        timestamp deleted_at
        uuid created_by FK
    }

    documents {
        uuid id PK
        varchar title
        text file_url
        timestamp created_at
        timestamp updated_at
        timestamp deleted_at
        uuid user_id FK
        uuid company_id FK
        uuid client_id FK
        uuid document_type_id FK
        uuid document_nature_id FK
        uuid document_location_id FK
        uuid created_by FK
    }