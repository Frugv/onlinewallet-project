package org.project.ownerapi.domain.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
public class CreateOwnerRequest {

    @NotBlank
    private UUID authId;

    @NotBlank
    @Pattern(regexp = "^[a-zA-Zа-яА-Я]+$", message = "Используй только латинские/кириллические буквы")
    private String firstName;

    @NotBlank
    @Pattern(regexp = "^[a-zA-Zа-яА-Я]+$", message = "Используй только латинские/кириллические буквы")
    private String lastName;

    @Past(message = "Ты из будущего!? Проверь дату рождения еще раз.")
    private LocalDate birthDate;

    @Email(message = "Введен некорректный e-mail адрес.")
    private String email;

    @Pattern(regexp = "(^$|[0-9]{11})", message = "Используй только цифры для указания номера телефона. Пример:89998887725")
    private String phoneNumber;

    private String address;
}
