# hcp_batch_project

Spring Boot 3 + Maven 기반의 배치 프로젝트 예제입니다.

## 포함 기능

- Spring Batch
- MyBatis
- Oracle DB 연결
- Swagger UI (OpenAPI)

## 실행 방법

1. Java 17 이상 설치
2. Oracle DB 접속 정보 환경 변수 설정

```bash
export ORACLE_DB_URL=jdbc:oracle:thin:@localhost:1521/XEPDB1
export ORACLE_DB_USERNAME=batch_user
export ORACLE_DB_PASSWORD=batch_password
```

3. 애플리케이션 실행

```bash
./mvnw spring-boot:run
# 또는
mvn spring-boot:run
```

## 주요 URL

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- DB 시간 조회: `GET /api/batch/db-time`
- 배치 실행: `POST /api/batch/run`

## 참고

- `spring.batch.jdbc.initialize-schema: always` 설정으로 배치 메타 테이블을 자동 생성합니다.
- Oracle 계정에 테이블 생성 권한이 있어야 합니다.
