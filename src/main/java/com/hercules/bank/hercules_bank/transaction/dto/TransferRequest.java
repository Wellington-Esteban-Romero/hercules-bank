package com.hercules.bank.hercules_bank.transaction.dto;

import com.hercules.bank.hercules_bank.transaction.validation.DifferentAccounts;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@DifferentAccounts
public class TransferRequest {
    @NotNull(message = "El campo sourceAccountId debe ser obligatorio")
    private Long fromAccountId;
    @NotNull(message = "El campo targetAccountId debe ser obligatorio")
    private Long toAccountId;
    @NotNull(message = "El campo amount debe ser obligatorio")
    @Positive(message = "El monto debe ser mayor de 0")
    private BigDecimal amount;
}
