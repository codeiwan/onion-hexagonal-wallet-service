# 💳 Wallet Service: Onion + Hexagonal Architecture 실습

이 프로젝트는 **양파 아키텍처**(Onion Architecture)의 계층 구조와 **헥사고날 아키텍처**(Hexagonal Architecture)의 포트 앤 어댑터(Ports and Adapters) 패턴을 결합하여 설계된 스프링 부트 기반의 결제 시스템 예제입니다.

기술적인 환경(DB, 프레임워크)으로부터 **비즈니스 로직을 완벽하게 격리**하여 유지보수성과 테스트 용이성을 극대화하는 것을 목적으로 합니다.

---

## 📚 아키텍처 상세 설명

이 프로젝트는 현대 소프트웨어 설계의 두 가지 핵심 아키텍처를 접목하여 시스템의 견고함을 확보했습니다.

### 1. 헥사고날 아키텍처 (Hexagonal Architecture)
'**포트 앤 어댑터**(Ports and Adapters)'라고도 불리며, 애플리케이션의 핵심 비즈니스 로직을 외부 요소(UI, 데이터베이스, 외부 API 등)로부터 격리하는 것이 핵심입니다.

* **포트(Port):** 내부 영역이 외부와 소통하기 위해 정의한 **인터페이스**입니다.
    * *Inbound Port:* 외부에서 내부로 들어오는 요청 (예: `PaymentUseCase`)
    * *Outbound Port:* 내부에서 외부 기능을 사용하기 위한 통로 (예: `WalletRepositoryPort`)
* **어댑터(Adapter):** 포트를 실제로 구현하거나 포트를 사용하는 **구체적인 기술**입니다.
    * *Inbound Adapter:* REST Controller, CLI 등 요청을 받는 영역
    * *Outbound Adapter:* JPA Repository 구현체, 외부 API 클라이언트 등
* **핵심 가치:** 외부 기술이 바뀌더라도(예: MySQL -> MongoDB) 포트는 변하지 않으므로 애플리케이션 내부 로직을 수정할 필요가 없습니다.



### 2. 양파 아키텍처 (Onion Architecture)
양파 아키텍처는 도메인을 중심에 두고 여러 겹의 계층이 감싸고 있는 형태를 띠며, **'의존성 방향'**을 엄격하게 관리합니다.

* **계층 구조:**
    1.  **Domain Model (중심):** 비즈니스 규칙의 정수(Entity, VO). 프레임워크 의존성이 없는 순수 Java 코드.
    2.  **Domain Service:** 엔티티만으로 해결하기 어려운 비즈니스 로직 처리.
    3.  **Application Service:** 유즈케이스를 처리하고 도메인 로직을 조합.
    4.  **Infrastructure/UI (가장 바깥쪽):** DB, 웹 프레임워크 등 구체적인 기술 사양.
* **핵심 가치 (Dependency Rule):** 모든 의존성은 반드시 **바깥쪽에서 안쪽으로만** 향해야 합니다. 안쪽 계층은 바깥쪽 계층의 존재를 전혀 알지 못하므로, 기술적 환경 변화에 영향을 받지 않는 '도메인 순수성'을 유지합니다.



---

## 📁 프로젝트 구조 (Package Structure)

```text
io.fintech.wallet
├── domain (양파의 심장: 순수 Java)
│   └── model          # Wallet, Money (핵심 비즈니스 규칙 및 상태)
├── application (유즈케이스 및 포트)
│   ├── port
│   │   ├── in         # PaymentUseCase (입력 포트 인터페이스)
│   │   └── out        # WalletRepositoryPort, PaymentGatewayPort (출력 포트 인터페이스)
│   └── service        # PaymentService (비즈니스 흐름 제어 및 도메인 모델 조합)
├── adapter (외부 기술 구현체)
│   ├── in
│   │   └── web        # PaymentController, GlobalExceptionHandler (REST API 어댑터)
│   └── out
│       ├── persistence # WalletJpaEntity, WalletPersistenceAdapter (MySQL/JPA 어댑터)
│       └── external    # PaymentGatewayAdapter (외부 결제사 연동 어댑터)
└── infrastructure (프레임워크 및 공통 설정)
    └── config         # DataInitializer (테스트용 초기 데이터 설정)
```

---

## 🛠 Tech Stack

* **Language:** Java 17
* **Framework:** Spring Boot 3.5.9
* **Build Tool:** Gradle (Groovy)
* **Database:** MySQL 8.0 (Docker)
* **ORM:** Spring Data JPA

---

## 💡 핵심 설계 포인트 (Design Strategy)

### 1. 도메인 모델의 순수성 (Domain Purity)
`domain.model.Wallet` 클래스는 `@Entity`나 `@Component` 같은 프레임워크 어노테이션을 전혀 사용하지 않습니다. 이는 특정 기술에 종속되지 않은 순수한 비즈니스 로직의 힘을 보여줍니다.

### 2. 포트 앤 어댑터를 통한 기술 교체성 (DIP)
`PaymentService`는 실제 구현체가 아닌 `Port` 인터페이스에만 의존합니다. 나중에 MySQL을 다른 DB로 바꾸거나, 새로운 결제 수단을 추가하더라도 서비스 로직은 수정할 필요가 없는 '플러그인' 구조를 실천합니다.

### 3. 명확한 예외 번역 (Exception Mapping)
`GlobalExceptionHandler`를 통해 도메인 계층의 비즈니스 예외(`IllegalStateException`)를 웹 환경에 맞는 HTTP 상태 코드(400 Bad Request)와 메시지로 번역하여 어댑터의 책임을 명확히 합니다.

---

## 🚀 실행 및 테스트 가이드 (Getting Started)

### 1. 인프라 준비 (Docker)
프로젝트 루트 폴더에서 다음 명령어를 실행하여 MySQL 컨테이너를 구동합니다.
```bash
docker-compose up -d
```

### 2. 애플리케이션 실행
```bash
./gradlew bootRun
```

### 3. 테스트 시나리오 실행

**A. 정상 결제 테스트 (Success)**
시스템 구동 시 `user-1`에게 100,000원이 초기 할당됩니다.
```bash
curl -X POST http://localhost:8080/api/v1/payments \
     -H "Content-Type: application/json" \
     -d '{"userId": "user-1", "amount": 5000}'
```
* **결과:** "결제가 완료되었습니다." 응답 및 콘솔 로그 확인.

**B. 잔액 부족 테스트 (Business Failure)**
보유 금액(100,000원)을 초과하는 금액으로 결제를 시도합니다.
```bash
curl -X POST http://localhost:8080/api/v1/payments \
     -H "Content-Type: application/json" \
     -d '{"userId": "user-1", "amount": 200000}'
```
* **결과:** `{"message": "잔액이 부족합니다."}` 응답과 함께 HTTP 400 상태 코드 반환.