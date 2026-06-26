package com.bank.publicinfo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Audit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "entity_type", length = 40, nullable = true)
    private String entityType;

    @Column(name = "operation_type", length = 255, nullable = true)
    private String operationType;

    @Column(name = "created_by", length = 255, nullable = true)
    private String createdBy;

    @Column(name = "modified_by", length = 255, nullable = true)
    private String modifiedBy;

    @Column(name = "created_at", nullable = true)
    private LocalDateTime createdAt;

    @Column(name = "modified_at", nullable = true)
    private LocalDateTime modifiedAt;

    @Column(name = "new_entity_json", columnDefinition = "text", nullable = true)
    private String newEntityJson;
}
