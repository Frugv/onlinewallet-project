package org.project.walletservice.repository;

import org.project.walletservice.database.entity.Wallet;
import org.project.walletapi.database.entity.enums.WalletType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, UUID> {

    boolean existsByOwnerId(UUID ownerId);

    List<Wallet> findAllByWalletType(WalletType walletType);
}
