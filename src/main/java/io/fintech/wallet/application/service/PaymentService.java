package io.fintech.wallet.application.service;

import io.fintech.wallet.application.port.in.PaymentUseCase;
import io.fintech.wallet.application.port.out.PaymentGatewayPort;
import io.fintech.wallet.application.port.out.WalletRepositoryPort;
import io.fintech.wallet.domain.model.Money;
import io.fintech.wallet.domain.model.Wallet;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PaymentService implements PaymentUseCase {

    private final WalletRepositoryPort walletRepositoryPort;
    private final PaymentGatewayPort paymentGatewayPort;

    @Override
    @Transactional
    public void executePayment(String userId, Money amount) {
        // 1. DB에서 사용자 지갑 조회 (Port Out 사용)
        Wallet wallet = walletRepositoryPort.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("지갑을 찾을 수 없습니다."));

        // 2. 도메인 모델에게 비즈니스 로직(출금) 위임 (Domain 사용)
        // 여기서 잔액 부족 시 도메인 모델 내부에서 예외가 발생합니다.
        wallet.withdraw(amount);

        // 3. 외부 결제 대행사(PG)에 결제 요청 (Port Out 사용)
        paymentGatewayPort.requestPayment(userId, amount);

        // 4. 변경된 지갑 상태 저장 (Port Out 사용)
        walletRepositoryPort.save(wallet);
    }
}