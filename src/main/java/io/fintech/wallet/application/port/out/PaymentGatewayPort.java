package io.fintech.wallet.application.port.out;

import io.fintech.wallet.domain.model.Money;

public interface PaymentGatewayPort {
    void requestPayment(String userId, Money amount);
}
