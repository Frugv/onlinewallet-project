package org.project.walletservice.service;

import org.project.walletapi.database.entity.enums.TransactionType;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

public interface TransactionService {

    @Transactional
    void logTransaction(TransactionType transactionType, BigDecimal amount, UUID idTransactionOwner, UUID idTargetOwner);
}
