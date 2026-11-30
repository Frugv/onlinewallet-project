package org.project.wallet.converter.wallet;

import org.project.wallet.database.entity.Wallet;
import org.project.wallet.domain.request.CreateWalletRequest;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class RequestToCreateWalletResponseConverter {

    public Wallet convert(CreateWalletRequest createWalletRequest, UUID ownerId, Double interestRate, String encryptedPin) {
        Wallet wallet = new Wallet();
        wallet.setWalletType(createWalletRequest.getWalletType());
        wallet.setCreditLine(createWalletRequest.getCreditLine());
        wallet.setOwnerId(ownerId);
        wallet.setInterestRate(interestRate);
        wallet.setInterestAccrual(0.0);
        wallet.setEncryptedPin(encryptedPin);

        return wallet;
    }
}
