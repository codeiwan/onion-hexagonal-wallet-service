package io.fintech.wallet.application.port.out;

import io.fintech.wallet.domain.model.Wallet;
import java.util.Optional;

public interface WalletRepositoryPort {
    Optional<Wallet> findByUserId(String userId);
    void save(Wallet wallet);
}
