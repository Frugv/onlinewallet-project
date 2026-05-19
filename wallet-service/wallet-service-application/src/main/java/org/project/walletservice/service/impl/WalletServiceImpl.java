package org.project.walletservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.project.walletapi.database.entity.enums.WalletType;
import org.project.walletapi.domain.request.CreateWalletRequest;
import org.project.walletapi.domain.response.WalletResponse;
import org.project.walletservice.converter.wallet.RequestToCreateWalletResponseConverter;
import org.project.walletservice.converter.wallet.WalletToCreateWalletResponseConverter;
import org.project.walletservice.database.entity.Wallet;
import org.project.walletservice.exception.owner.OwnerNotFoundException;
import org.project.walletservice.exception.wallet.InvalidCreditLineDebitWalletException;
import org.project.walletservice.exception.wallet.WalletNotFoundException;
import org.project.walletservice.exception.wallet.WalletWithBalanceCannotBeDeletedException;
import org.project.walletservice.repository.WalletRepository;
import org.project.walletservice.service.IntegrationOwnerService;
import org.project.walletservice.service.WalletService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WalletServiceImpl implements WalletService {

    private final WalletRepository walletRepository;
    private final IntegrationOwnerService integrationOwnerService;
    private final WalletToCreateWalletResponseConverter walletToCreateWalletResponseConverter;
    private final RequestToCreateWalletResponseConverter createWalletResponseConverter;

    @Transactional
    @Override
    public WalletResponse createWallet(CreateWalletRequest createWalletRequest) {
        isOwnerExists(createWalletRequest.getUserId());

        checkNoCreditLineForDebitWallet(createWalletRequest);
        Double interestRate = setInterestRateForWallet(createWalletRequest);

        Wallet wallet = createWalletResponseConverter.convert(createWalletRequest, createWalletRequest.getUserId(), interestRate);
        walletRepository.save(wallet);

        return walletToCreateWalletResponseConverter.convert(wallet);
    }

    private void isOwnerExists(UUID ownerId) {
        if (!integrationOwnerService.isOwnerExists(ownerId)) {
            throw new OwnerNotFoundException(ownerId);
        }
    }

    private Double setInterestRateForWallet(CreateWalletRequest createWalletRequest) {
        if (createWalletRequest.getWalletType().equals(WalletType.CREDIT)) {
            return 10.0;
        }

        return 0.0;
    }

    private void checkNoCreditLineForDebitWallet(CreateWalletRequest createWalletRequest) {
        if (createWalletRequest.getWalletType().equals(WalletType.DEBIT) && createWalletRequest.getCreditLine().signum() != 0) {
            throw new InvalidCreditLineDebitWalletException();
        }
    }

    @Override
    public WalletResponse findWalletById(UUID id) {
        Wallet wallet = walletRepository.findById(id)
                .orElseThrow(() -> new WalletNotFoundException(id));

        return walletToCreateWalletResponseConverter.convert(wallet);
    }

    @Override
    public List<WalletResponse> findAllWallets() {
        return walletRepository.findAll().stream()
                .map(walletToCreateWalletResponseConverter::convert)
                .toList();
    }

    @Transactional
    @Override
    public void deleteWallet(UUID id) {
        Wallet wallet = walletRepository.findById(id)
                .orElseThrow(() -> new WalletNotFoundException(id));

        verifyWalletBalanceAboveZero(wallet);

        walletRepository.delete(wallet);
    }

    private void verifyWalletBalanceAboveZero(Wallet wallet) {
        if (wallet.getBalance().compareTo(BigDecimal.ZERO) != 0) {
            throw new WalletWithBalanceCannotBeDeletedException(wallet.getId());
        }
    }

    @Override
    public boolean existsByOwnerId(UUID ownerId) {
        return walletRepository.existsByOwnerId(ownerId);
    }
}
