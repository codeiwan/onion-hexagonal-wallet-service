package io.fintech.wallet.adapter.out.external;

import io.fintech.wallet.application.port.out.PaymentGatewayPort;
import io.fintech.wallet.domain.model.Money;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class PaymentGatewayAdapter implements PaymentGatewayPort {

    @Override
    public void requestPayment(String userId, Money amount) {
        // 실제로는 여기서 RestTemplate이나 WebClient로 외부 API를 호출합니다.
        log.info("PG사에 결제 요청 중... 사용자: {}, 금액: {}", userId, amount.getAmount());
        log.info("PG사 결제 승인 완료");
    }
}
