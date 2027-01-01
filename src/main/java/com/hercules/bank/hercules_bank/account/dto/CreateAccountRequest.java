package com.hercules.bank.hercules_bank.account.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateAccountRequest {

    @NotBlank(message = "El número de cuenta es obligatorio")
    private String accountNumber;

    @NotBlank(message = "El ower name debe ser obligatoio")
    private String ownerName;

    @NotBlank(message = "El email deber ser obligatorio")
    @Email(message = "El email es incorrecto")
    private String email;

    @NotBlank(message = "El type debe ser obligatorio")
    private String type;

    @PositiveOrZero(message = "El balance no puede ser cero")
    private BigDecimal balance;
}
