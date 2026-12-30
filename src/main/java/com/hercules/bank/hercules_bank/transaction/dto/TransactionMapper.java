package com.hercules.bank.hercules_bank.transaction.dto;

import com.hercules.bank.hercules_bank.transaction.model.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "type", ignore = true)
    @Mapping(target = "fee", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createAt", ignore = true)
    Transaction toEntity (TransferRequest request);

    TransactionResponse toResponse (Transaction t);

}
