package org.project.ownerapi.domain.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import org.project.ownerapi.database.entity.enums.DocumentType;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
public class CreateDocumentRequest {

    @NotNull
    private UUID userId;

    private DocumentType documentType;

    @Pattern(regexp = "^[А-Я0-9]+$", message = "Используй только кириллические буквы в сочетании с цифрами")
    private String series;

    @Pattern(regexp = "^[0-9]+$", message = "Используй только цифры")
    private String number;

    private String issuedBy;

    private LocalDate issuedWhen;

    private LocalDate validUntil;
}
