package io.fintech.wallet.domain.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class WalletTest {

    @Test
    @DisplayName("지갑에서 잔액보다 큰 금액을 출금하면 예외가 발생한다")
    void withdraw_fail_insufficient_balance() {
        // given
        Wallet wallet = new Wallet(1L, "user-A", Money.of(5000));

        // when & then
        assertThrows(IllegalStateException.class, () -> {
            wallet.withdraw(Money.of(10000));
        });
    }

    @Test
    @DisplayName("정상적인 금액을 입금하고 출금하면 잔액이 정확히 계산된다")
    void wallet_transaction_success() {
        // given
        Wallet wallet = new Wallet(1L, "user-A", Money.of(10000));

        // when
        wallet.deposit(Money.of(5000));  // 15000
        wallet.withdraw(Money.of(3000)); // 12000

        // then
        assertEquals(Money.of(12000), wallet.getBalance());
    }
}
