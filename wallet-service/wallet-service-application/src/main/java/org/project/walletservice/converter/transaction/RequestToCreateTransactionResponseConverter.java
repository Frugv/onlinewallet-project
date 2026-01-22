package org.project.walletservice.converter.transaction;

import lombok.RequiredArgsConstructor;
import org.project.walletservice.database.entity.Transaction;
import org.project.walletapi.database.entity.enums.TransactionType;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class RequestToCreateTransactionResponseConverter {

    public Transaction convert(TransactionType transactionType, BigDecimal money, UUID transactionOwner, UUID targetOwner) {
        Transaction transaction = new Transaction();
        transaction.setTransactionType(transactionType);
        transaction.setMoney(money);
        transaction.setTransactionOwner(transactionOwner);
        transaction.setTargetOwner(targetOwner);

        return transaction;
    }
}
