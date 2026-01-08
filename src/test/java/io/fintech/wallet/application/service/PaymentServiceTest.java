package io.fintech.wallet.application.service;

import io.fintech.wallet.application.port.out.PaymentGatewayPort;
import io.fintech.wallet.application.port.out.WalletRepositoryPort;
import io.fintech.wallet.domain.model.Money;
import io.fintech.wallet.domain.model.Wallet;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock private WalletRepositoryPort walletRepositoryPort;
    @Mock private PaymentGatewayPort paymentGatewayPort;

    @InjectMocks private PaymentService paymentService;

    @Test
    @DisplayName("결제 프로세스가 순서대로 정상 동작한다")
    void payment_flow_success() {
        // given
        String userId = "user-123";
        Money amount = Money.of(5000);
        Wallet wallet = new Wallet(1L, userId, Money.of(10000));

        given(walletRepositoryPort.findByUserId(userId)).willReturn(Optional.of(wallet));

        // when
        paymentService.executePayment(userId, amount);

        // then
        verify(paymentGatewayPort).requestPayment(userId, amount); // PG 호출 확인
        verify(walletRepositoryPort).save(wallet);                 // 저장 호출 확인
    }
}