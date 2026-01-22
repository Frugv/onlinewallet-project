package org.project.walletservice.converter.wallet;

import org.project.walletservice.database.entity.Wallet;
import org.project.walletapi.domain.response.WalletResponse;
import org.springframework.stereotype.Service;

@Service
public class WalletToCreateWalletResponseConverter {

    public WalletResponse convert(Wallet wallet) {

        return new WalletResponse(
                wallet.getId(),
                wallet.getOwnerId(),
                wallet.getBalance(),
                wallet.getWalletType(),
                wallet.getCreditLine(),
                wallet.getInterestRate(),
                wallet.getInterestAccrual()
        );
    }
}
