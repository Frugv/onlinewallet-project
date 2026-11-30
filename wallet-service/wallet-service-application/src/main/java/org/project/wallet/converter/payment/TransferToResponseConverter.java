package org.project.wallet.converter.payment;

import org.project.wallet.database.entity.Wallet;
import org.project.wallet.domain.request.TransferRequest;
import org.project.wallet.domain.response.TransferResponse;
import org.springframework.stereotype.Service;

@Service
public class TransferToResponseConverter {

    public TransferResponse convert(Wallet sourceWallet,
                                    Wallet targetWallet,
                                    TransferRequest transferRequest) {

        return new TransferResponse(
                sourceWallet.getId(),
                targetWallet.getId(),
                transferRequest.getTransferMoney(),
                sourceWallet.getBalance()
        );
    }
}
