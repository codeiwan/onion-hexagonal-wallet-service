package io.fintech.wallet.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface WalletJpaRepository extends JpaRepository<WalletJpaEntity, Long> {
    Optional<WalletJpaEntity> findByUserId(String userId);
}
