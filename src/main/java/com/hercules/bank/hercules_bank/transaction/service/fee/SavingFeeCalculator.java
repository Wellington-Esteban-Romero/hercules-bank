package com.hercules.bank.hercules_bank.transaction.service.fee;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class SavingFeeCalculator implements FeeCalculator{
    @Override
    public boolean supports(String accountType) {
        return "SAVING".equals(accountType);
    }

    @Override
    public BigDecimal calculate(BigDecimal amount) {
        return amount.multiply(new BigDecimal(0.01));
    }
}
