package org.project.wallet.service.impl;

import lombok.RequiredArgsConstructor;
import org.project.wallet.database.entity.enums.TransactionType;
import org.project.wallet.domain.request.AmountRequest;
import org.project.wallet.domain.request.TransferRequest;
import org.project.wallet.domain.response.TransferResponse;
import org.project.wallet.domain.response.WalletResponse;
import org.project.wallet.config.properties.InterestAccrualProperties;
import org.project.wallet.converter.payment.TransferToResponseConverter;
import org.project.wallet.converter.wallet.WalletToCreateWalletResponseConverter;
import org.project.wallet.database.entity.Wallet;
import org.project.wallet.exception.payment.credit.MinimumTransferMoneyException;
import org.project.wallet.exception.payment.credit.TransferInsufficientMoneyException;
import org.project.wallet.exception.payment.credit.WithrawInsufficientMoneyException;
import org.project.wallet.exception.payment.debit.OperationInsufficientMoneyException;
import org.project.wallet.exception.wallet.WalletNotFoundException;
import org.project.wallet.repository.WalletRepository;
import org.project.wallet.service.InterestAccrualService;
import org.project.wallet.service.PaymentService;
import org.project.wallet.service.PinEncryptionService;
import org.project.wallet.service.TransactionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final TransactionService transactionService;
    private final InterestAccrualService interestAccrualService;
    private final PinEncryptionService pinEncryptionService;

    private final WalletRepository walletRepository;
    private final InterestAccrualProperties applicationConfig;

    private final WalletToCreateWalletResponseConverter walletToCreateWalletResponseConverter;
    private final TransferToResponseConverter transferToResponseConverter;

    @Transactional
    @Override
    public WalletResponse deposit(UUID walletId, AmountRequest amount) {
        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new WalletNotFoundException(walletId));

        BigDecimal balance = wallet.getBalance().add(amount.getAmount());

        wallet.setBalance(balance);
        walletRepository.save(wallet);

        transactionService.logTransaction(
                TransactionType.DEPOSIT,
                amount.getAmount(),
                wallet.getOwnerId(),
                applicationConfig.getDefaultUserId()
        );

        return walletToCreateWalletResponseConverter.convert(wallet);
    }

    @Transactional
    @Override
    public WalletResponse withdraw(UUID walletId, AmountRequest amountRequest) {
        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new WalletNotFoundException(walletId));

        String storedPin = pinEncryptionService.decryptPin(wallet.getEncryptedPin());

        if (!storedPin.equals(amountRequest.getPin())) {
            throw new SecurityException("Invalid pin");
        }

        BigDecimal balance = getBalanceAfterWithdrawalProcessed(amountRequest.getAmount(), wallet);

        wallet.setBalance(balance);
        walletRepository.save(wallet);

        transactionService.logTransaction(
                TransactionType.WITHDRAW,
                amountRequest.getAmount(),
                wallet.getOwnerId(),
                applicationConfig.getDefaultUserId()
        );

        return walletToCreateWalletResponseConverter.convert(wallet);
    }

    private BigDecimal getBalanceAfterWithdrawalProcessed(BigDecimal amount, Wallet wallet) {
        return switch (wallet.getWalletType()) {
            case DEBIT -> processDebitTransaction(amount, wallet);
            case CREDIT -> creditWithdrawalProcessed(amount, wallet);
        };
    }

    private BigDecimal processDebitTransaction(BigDecimal amount, Wallet wallet) {
        if (wallet.getBalance().compareTo(amount) < 0) {
            throw new OperationInsufficientMoneyException(wallet.getId(), wallet.getBalance());
        }

        return wallet.getBalance().subtract(amount);
    }

    private BigDecimal creditWithdrawalProcessed(BigDecimal amount, Wallet wallet) {
        BigDecimal availableBalance = wallet.getBalance().add(wallet.getCreditLine());
        BigDecimal amountWithCommission = interestAccrualService.accrueWithdrawalRate(amount);


        if (availableBalance.compareTo(amountWithCommission) < 0) {
            throw new WithrawInsufficientMoneyException(wallet.getId(), wallet.getBalance());
        }

        return wallet.getBalance().subtract(amountWithCommission);
    }

    @Transactional
    @Override
    public TransferResponse transfer(UUID sourceWalletId, TransferRequest transferRequest) {
        Wallet sourceWallet = walletRepository.findById(sourceWalletId)
                .orElseThrow(() -> new WalletNotFoundException(sourceWalletId));

        Wallet targetWallet = walletRepository.findById(transferRequest.getTargetWalletId())
                .orElseThrow(() -> new WalletNotFoundException(transferRequest.getTargetWalletId()));

        BigDecimal sourceWalletBalance = getBalanceAfterTransferProcessed(transferRequest.getTransferMoney(), sourceWallet);

        sourceWallet.setBalance(sourceWalletBalance);
        targetWallet.setBalance(targetWallet.getBalance().add(transferRequest.getTransferMoney()));
        walletRepository.saveAll(List.of(sourceWallet, targetWallet));

        transactionService.logTransaction(
                TransactionType.TRANSFER,
                transferRequest.getTransferMoney(),
                sourceWallet.getOwnerId(),
                targetWallet.getOwnerId()
        );

        return transferToResponseConverter.convert(sourceWallet, targetWallet, transferRequest);
    }

    private BigDecimal getBalanceAfterTransferProcessed(BigDecimal amount, Wallet wallet) {
        return switch (wallet.getWalletType()) {
            case DEBIT -> processDebitTransaction(amount, wallet);
            case CREDIT -> creditTransferProcessed(amount, wallet);
        };
    }

    private BigDecimal creditTransferProcessed(BigDecimal amount, Wallet wallet) {
        BigDecimal availableBalance = wallet.getBalance().add(wallet.getCreditLine());
        BigDecimal amountWithCommission = interestAccrualService.accrueTransferRate(amount);

        if (amount.compareTo(BigDecimal.valueOf(400)) < 0) {
            throw new MinimumTransferMoneyException(wallet.getId());
        }

        if (availableBalance.compareTo(amountWithCommission) < 0) {
            throw new TransferInsufficientMoneyException(wallet.getId(), wallet.getBalance());
        }

        return wallet.getBalance().subtract(amountWithCommission);
    }
}
