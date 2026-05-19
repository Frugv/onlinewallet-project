package org.project.walletservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.project.walletapi.database.entity.enums.TransactionType;
import org.project.walletservice.converter.transaction.RequestToCreateTransactionResponseConverter;
import org.project.walletservice.database.entity.Transaction;
import org.project.walletservice.repository.TransactionRepository;
import org.project.walletservice.service.TransactionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    private final RequestToCreateTransactionResponseConverter requestToCreateTransactionResponseConverter;

    @Transactional
    @Override
    public void logTransaction(TransactionType transactionType, BigDecimal amount, UUID idTransactionOwner, UUID idTargetOwner) {
        Transaction transaction = requestToCreateTransactionResponseConverter.convert(
                transactionType,
                amount,
                idTransactionOwner,
                idTargetOwner
        );

        transactionRepository.save(transaction);
    }
}
