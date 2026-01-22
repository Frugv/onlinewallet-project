package org.project.walletapi.api.restapi;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.project.walletapi.domain.request.AmountRequest;
import org.project.walletapi.domain.request.TransferRequest;
import org.project.walletapi.domain.response.TransferResponse;
import org.project.walletapi.domain.response.WalletResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.UUID;

@Tag(
        name = "Controller: Owner's payments",
        description = "API методов: Owner's payments"
)
@RequestMapping("/payments")
public interface PaymentRestApi {

    @Operation(
            summary = "Deposit money into a wallet",
            description = "POST method deposit money into a wallet"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Deposit successfully processed"
            )
    })
    @PostMapping("/{walletId}/deposit")
    WalletResponse deposit(@PathVariable("walletId") UUID walletId, @RequestBody AmountRequest amount);

    @Operation(
            summary = "Withdraw money from a wallet",
            description = "POST method withdraw money into a wallet"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Withdraw successfully processed"
            )
    })
    @PostMapping("/{walletId}/withdraw")
    WalletResponse withdraw(@PathVariable("walletId") UUID walletId, @RequestBody AmountRequest amount);

    @Operation(
            summary = "Transfer money between wallets",
            description = "POST method transfer money between wallets"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Transfer completed successfully"
            )
    })
    @PostMapping("/{sourceWalletId}/transfer")
    TransferResponse transfer(@PathVariable("sourceWalletId") UUID sourceWalletId,
                              @RequestBody TransferRequest transferRequest);
}
