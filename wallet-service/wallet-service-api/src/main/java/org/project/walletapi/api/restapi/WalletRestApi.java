package org.project.walletapi.api.restapi;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.project.walletapi.domain.request.CreateWalletRequest;
import org.project.walletapi.domain.response.WalletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.UUID;

@Tag(
        name = "Controller: Owner's wallets",
        description = "API методов: Owner's wallets"
)
@RequestMapping("/wallets")
public interface WalletRestApi {

    @Operation(
            summary = "Create wallet",
            description = "POST method create wallet"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Create wallet"
            )
    })
    @PostMapping()
    WalletResponse createWallet(@Valid @RequestBody CreateWalletRequest createWalletRequest);

    @Operation(
            summary = "Find wallet by id",
            description = "GET method find wallet by id"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Wallet find"
            )
    })
    @GetMapping("/{walletId}")
    WalletResponse findWalletById(@PathVariable("walletId") UUID id);

    @Operation(
            summary = "Find all exiting wallets",
            description = "GET method find all wallets"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Wallets find"
            )
    })
    @GetMapping()
    List<WalletResponse> findAllWallets();

    @Operation(
            summary = "Delete wallet by id",
            description = "DELETE method delete wallet by id"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Delete wallet"
            )
    })
    @DeleteMapping("/{walletId}")
    ResponseEntity<?> deleteWallet(@PathVariable("walletId") UUID id);

    @GetMapping("/internal/wallets/exists-owner/{ownerId}")
    boolean existsByOwnerId(@PathVariable("ownerId") UUID ownerId);
}
