package com.gestorfiscal.api.core.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

@Entity
@Table(name = "test_entities")
@Getter
@Setter
@NoArgsConstructor
@SQLDelete(sql = "UPDATE test_entities SET deleted_at = NOW() WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class TestEntity extends BaseEntity {
    private String name;

    public TestEntity(String name) {
        this.name = name;
    }
}
