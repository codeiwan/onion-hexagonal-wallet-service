package io.fintech.wallet.application.port.in;

import io.fintech.wallet.domain.model.Money;

public interface PaymentUseCase {
    // 사용자가 얼마를 결제한다는 유즈케이스를 정의
    void executePayment(String userId, Money amount);
}
