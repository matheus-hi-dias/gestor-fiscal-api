package com.gestorfiscal.api.core.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "companies")
@Getter
@Setter
@NoArgsConstructor
public class Company {
    @Id
    private UUID id;
    private String name;
    private String status;
    private LocalDateTime createdAt;

    public Company(UUID id, String name, String status) {
        this.id = id;
        this.name = name;
        this.status = status;
        this.createdAt = LocalDateTime.now();
    }
}
