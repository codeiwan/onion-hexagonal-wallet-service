package io.fintech.wallet.adapter.in.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 도메인이나 서비스에서 던진 IllegalStateException을 가로챕니다.
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, String>> handleBusinessException(IllegalStateException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST) // 500 대신 400(Bad Request) 반환
                .body(Map.of("message", ex.getMessage())); // "잔액이 부족합니다." 전달
    }

    // 그 외 예상치 못한 예외 처리
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIdNotFoundException(IllegalArgumentException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("message", ex.getMessage()));
    }
}
