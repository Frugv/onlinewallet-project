package org.project.ownerapi.domain.request;

import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class UpdateDocumentRequest {

    @Pattern(regexp = "^[А-Я0-9]+$", message = "Используй только кириллические буквы в сочетании с цифрами")
    private String series;

    @Pattern(regexp = "^[0-9]+$", message = "Используй только цифры")
    private String number;

    private String issuedBy;

    private LocalDate issuedWhen;

    private LocalDate validUntil;
}
