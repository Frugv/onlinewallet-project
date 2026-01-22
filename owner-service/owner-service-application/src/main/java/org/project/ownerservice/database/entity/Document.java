package org.project.ownerservice.database.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.project.ownerapi.database.entity.enums.DocumentType;

import java.time.LocalDate;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Getter
@Setter
@Table(name = "document")
public class Document extends BaseEntity {

    private UUID ownerId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DocumentType documentType;

    @Column(nullable = false)
    private String series;

    @Column(nullable = false)
    private String number;

    @Column(nullable = false)
    private String issuedBy;

    @Column(nullable = false)
    private LocalDate issuedWhen;

    @Column(nullable = false)
    private LocalDate validUntil;
}
