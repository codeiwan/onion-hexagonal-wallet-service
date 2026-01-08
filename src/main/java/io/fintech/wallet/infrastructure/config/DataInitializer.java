package io.fintech.wallet.infrastructure.config;

import io.fintech.wallet.adapter.out.persistence.WalletJpaEntity;
import io.fintech.wallet.adapter.out.persistence.WalletJpaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(WalletJpaRepository repository) {
        return args -> {
            // 테스트용 유저 'user-1'에게 100,000원을 넣어줍니다.
            if (repository.findByUserId("user-1").isEmpty()) {
                repository.save(new WalletJpaEntity(null, "user-1", BigDecimal.valueOf(100000)));
                System.out.println(">>> 테스트 데이터 'user-1' 지갑 생성 완료 (잔액: 100,000원)");
            }
        };
    }
}
