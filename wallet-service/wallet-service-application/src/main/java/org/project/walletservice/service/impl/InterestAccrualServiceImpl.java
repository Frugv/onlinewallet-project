package org.project.walletservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.project.walletapi.database.entity.enums.TransactionType;
import org.project.walletservice.config.properties.InterestAccrualProperties;
import org.project.walletservice.database.entity.Wallet;
import org.project.walletapi.database.entity.enums.WalletType;
import org.project.walletservice.repository.WalletRepository;
import org.project.walletservice.service.InterestAccrualService;
import org.project.walletservice.service.TransactionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InterestAccrualServiceImpl implements InterestAccrualService {

    private final TransactionService transactionService;
    private final InterestAccrualProperties applicationConfig;

    private final WalletRepository walletRepository;

    @Transactional
    @Override
    public void accrueMonthlyInterest() {
        List<Wallet> allCreditWallet = walletRepository.findAllByWalletType(WalletType.CREDIT);

        for (Wallet wallet : allCreditWallet) {
            accrueInterestForWallet(wallet);
        }
    }

    private void accrueInterestForWallet(Wallet wallet) {
        BigDecimal interest = calculateBalanceWithMonthlyRate(wallet);
        BigDecimal interestAccrual = BigDecimal.valueOf(wallet.getInterestAccrual());

        if (wallet.getBalance().compareTo(BigDecimal.ZERO) < 0) {
            BigDecimal balanceWithInterestRate = wallet.getBalance().subtract(interest);
            Double newInterestAccrual = Double.valueOf(String.valueOf(interestAccrual.add(interest)));

            wallet.setBalance(balanceWithInterestRate);
            wallet.setInterestAccrual(newInterestAccrual);
            walletRepository.save(wallet);

            transactionService.logTransaction(
                    TransactionType.INTEREST_ACCRUAL,
                    interest,
                    wallet.getOwnerId(),
                    applicationConfig.getDefaultUserId()
            );
        }
    }

    private BigDecimal calculateBalanceWithMonthlyRate(Wallet wallet) {

        return wallet.getBalance().abs().multiply(applicationConfig.getInterestMonthlyRate());
    }

    @Override
    public BigDecimal accrueWithdrawalRate(BigDecimal amount) {
        BigDecimal interest = amount.multiply(applicationConfig.getInterestWithdrawalRate());

        return amount.add(interest);
    }

    @Override
    public BigDecimal accrueTransferRate(BigDecimal amount) {
        BigDecimal interest = amount.multiply(applicationConfig.getInterestTransferRate());

        return amount.add(interest);
    }


}
