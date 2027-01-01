package com.hercules.bank.hercules_bank.transaction.validation;

import com.hercules.bank.hercules_bank.transaction.dto.TransferRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;


public class DifferentAccountValidator implements ConstraintValidator<DifferentAccounts, TransferRequest> {
    @Override
    public boolean isValid(TransferRequest value, ConstraintValidatorContext context) {
        if (value.getFromAccountId()==null || value.getToAccountId()==null || value.getAmount()==null) {
            return true;
        }
        return !value.getFromAccountId().equals(value.getToAccountId());
    }
}
