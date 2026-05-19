package org.project.walletservice.converter.wallet;

import org.project.walletservice.database.entity.Wallet;
import org.project.walletapi.domain.request.CreateWalletRequest;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class RequestToCreateWalletResponseConverter {

    public Wallet convert(CreateWalletRequest createWalletRequest, UUID ownerId, Double interestRate) {
        Wallet wallet = new Wallet();
        wallet.setWalletType(createWalletRequest.getWalletType());
        wallet.setCreditLine(createWalletRequest.getCreditLine());
        wallet.setOwnerId(ownerId);
        wallet.setInterestRate(interestRate);
        wallet.setInterestAccrual(0.0);

        return wallet;
    }
}
