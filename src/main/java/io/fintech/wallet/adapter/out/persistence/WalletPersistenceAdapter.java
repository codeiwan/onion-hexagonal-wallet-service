package io.fintech.wallet.adapter.out.persistence;

import io.fintech.wallet.application.port.out.WalletRepositoryPort;
import io.fintech.wallet.domain.model.Money;
import io.fintech.wallet.domain.model.Wallet;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class WalletPersistenceAdapter implements WalletRepositoryPort {

    private final WalletJpaRepository walletJpaRepository;

    @Override
    public Optional<Wallet> findByUserId(String userId) {
        return walletJpaRepository.findByUserId(userId)
                .map(entity -> new Wallet(
                        entity.getId(),
                        entity.getUserId(),
                        new Money(entity.getBalance())
                ));
    }

    @Override
    public void save(Wallet wallet) {
        // 도메인 모델을 JPA 엔티티로 변환하여 저장
        WalletJpaEntity entity = new WalletJpaEntity(
                wallet.getId(),
                wallet.getUserId(),
                wallet.getBalance().getAmount()
        );
        walletJpaRepository.save(entity);
    }
}
