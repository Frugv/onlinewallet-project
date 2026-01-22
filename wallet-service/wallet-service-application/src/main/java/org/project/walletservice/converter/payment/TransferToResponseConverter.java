package org.project.walletservice.converter.payment;

import org.project.walletservice.database.entity.Wallet;
import org.project.walletapi.domain.request.TransferRequest;
import org.project.walletapi.domain.response.TransferResponse;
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
