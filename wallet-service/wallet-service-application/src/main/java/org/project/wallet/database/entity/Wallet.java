package org.project.wallet.database.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.project.wallet.database.entity.enums.WalletType;

import java.math.BigDecimal;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Getter
@Setter
@Table(name = "wallet")
public class Wallet extends BaseEntity {

    private UUID ownerId;

    private BigDecimal balance = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private WalletType walletType;

    private BigDecimal creditLine = BigDecimal.ZERO;

    private Double interestRate;

    private Double interestAccrual;

    private String encryptedPin;
}
