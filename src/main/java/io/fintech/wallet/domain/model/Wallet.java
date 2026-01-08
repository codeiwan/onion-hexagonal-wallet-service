package io.fintech.wallet.domain.model;

public class Wallet {
    private final Long id;  // 지갑 식별자
    private final String userId;  // 소유자 ID
    private Money balance;  // 현재 잔액

    public Wallet(Long id, String userId, Money balance) {
        this.id = id;
        this.userId = userId;
        this.balance = balance;
    }

    // [비즈니스 로직] 출금: 잔액 검증 로직이 도메인 내부에 고립됨
    public void withdraw(Money amount) {
        this.balance = this.balance.minus(amount);
    }

    // [비즈니스 로직] 입금
    public void deposit(Money amount) {
        this.balance = this.balance.plus(amount);
    }

    public Long getId() { return id; }
    public String getUserId() { return userId; }
    public Money getBalance() { return balance; }
}
