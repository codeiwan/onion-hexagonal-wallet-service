package io.fintech.wallet.adapter.in.web;

import io.fintech.wallet.application.port.in.PaymentUseCase;
import io.fintech.wallet.domain.model.Money;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/payments")
public class PaymentController {

    private final PaymentUseCase paymentUseCase;

    @PostMapping
    public String pay(@RequestBody PaymentRequest request) {
        // 웹 계층의 요청을 도메인 모델(Money)로 변환하여 유즈케이스 호출
        paymentUseCase.executePayment(
                request.userId(),
                new Money(request.amount())
        );
        return "결제가 완료되었습니다.";
    }

    // 간단한 요청 DTO
    public record PaymentRequest(String userId, BigDecimal amount) {}
}
