package org.project.wallet.converter.wallet;

import org.project.wallet.database.entity.Wallet;
import org.project.wallet.domain.response.WalletResponse;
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
