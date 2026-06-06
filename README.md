# 🎫 고성능 티켓팅 시스템 구축 프로젝트

Redis와 nGrinder를 활용하여 대규모 트래픽을 견디는 티켓 예매 시스템을 구현합니다.

## 🏗️ 시스템 아키텍처


- **Application**: Spring Boot 3.2.5 (Java 21)
- **Database**: MySQL 8.0 (Docker) - 예매 내역 및 공연 정보 저장
- **Cache**: Redis (Docker) - 실시간 잔여 좌석 수 관리 (Atomic Operations)
- **Test**: nGrinder (Docker) - 부하 테스트 및 성능 측정

## 🛠️ 주요 구현 내용
1. **Docker 기반 인프라 구축**: MySQL, Redis, nGrinder를 컨테이너로 관리하여 독립적인 개발 환경 구성
2. **좌석 예약 동시성 제어**: Redis의 `DECR` 명령을 활용하여 수만 건의 동시 요청에도 정확한 좌석 차감 보장
3. **Layered Architecture**: Controller-Service-Repository-Entity 구조로 역할 분리

## 🚀 실행 방법
1. Docker 컨테이너 가동:
   `docker start local-db local-redis`
2. 애플리케이션 실행:
   `./mvnw spring-boot:run`
3. nGrinder로 부하 테스트:
   - Controller: `docker run --rm -p 80:80 ngrinder-controller`
   - Agent: `docker run --rm ngrinder-agent`
[ 내 컴퓨터 (Your Laptop) ]
┌────────────────────────────────────────────────────────────────────────────┐
│                                                                            │
│   1. [Spring Boot App] (본부)  ←─────── (2. API 호출) ──────── [Postman]     │
│      - 포트: 8080                                                            │
│      - 역할: 비즈니스 로직 처리 (예약, 조회)                                      │
│          │                                                                 │
│          ├────── (3. 영구 저장) ───────▶ [Docker: MySQL] (금고)              │
│          │                               - 포트: 3306                       │
│          │                               - 데이터: 콘서트 정보, 티켓 예매 내역      │
│          │                                                                 │
│          └────── (4. 빠른 처리) ───────▶ [Docker: Redis] (포스트잇)           │
│                                          - 포트: 6379                       │
│                                          - 데이터: 실시간 잔여 좌석 수            │
│                                                                            │
│   ----------------------------------------------------------------------   │
│                                                                            │
│   5. [Docker: nGrinder] (훈련소)                                            │
│      - Controller (지휘소): 포트 80                                          │
│      - Agent (일꾼): 가상 유저를 생성해 Spring Boot(8080)로 부하를 쏨             │
│                                                                            │
└────────────────────────────────────────────────────────────────────────────┘