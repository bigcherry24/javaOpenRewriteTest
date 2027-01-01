# Mobile Relay: Spring 5.1 -> 6.2/7 migration lab

Java 8 / Spring Framework 5.1.20 기반의 모바일 메시지 중계 샘플입니다. 실제 서비스의 모든 구성요소를 흉내 내기보다, OpenRewrite 자동 변환 전후를 비교할 수 있는 레거시 API를 의도적으로 남겼습니다.

## 실습 범위

- **Jakarta**: Servlet, Validation, Persistence, JAXB(`javax.*`) 사용처
- **Spring Core/Web**: `WebMvcConfigurerAdapter`, `HandlerInterceptorAdapter`, `ListenableFuture`, `AsyncRestTemplate`
- **Hibernate/JPA**: Hibernate 5 Criteria API와 `createSQLQuery`, `javax.persistence` 엔티티
- **XML**: `web.xml`, Spring XML, MyBatis mapper XML, `persistence.xml`
- **JDK 모듈**: Java 8 JDK에 포함됐던 JAXB `DatatypeConverter`

핵심 메시지 저장소는 요청대로 **MyBatis**입니다. Hibernate/JPA 코드는 의존성 업그레이드 때 생기는 차이를 체험하기 위한 격리된 실습 코드이며, MyBatis 경로와 동시에 운영하도록 구성한 것은 아닙니다.

## 실행

JDK 8과 Maven이 필요합니다. 이 프로젝트는 의도적으로 구형 API와 라이브러리를 포함하므로 Java 17+로 먼저 빌드하지 마세요.

이 작업공간에는 SDKMAN으로 Amazon Corretto 8 (`8.0.512.0+8.1-amzn`)을 추가 설치했습니다. 아래 명령은 **현재 터미널에서만** Java 8을 선택하며, 기본 Java 25 설정은 유지됩니다.

```bash
export JAVA_HOME=/usr/local/sdkman/candidates/java/8.0.512.0+8.1-amzn
export PATH="$JAVA_HOME/bin:$PATH"
hash -r
java -version
mvn -version
```

`java -version`과 `mvn -version` 모두 Java `1.8.0_512`를 표시하는지 확인한 뒤 빌드합니다.

```bash
mvn clean package
```

웹 컨테이너에 `target/mobile-relay.war`를 배포하면 MyBatis/H2 기반 API를 사용할 수 있습니다. `POST /api/relay` 요청 예:

```json
{
  "senderId": "app-42",
  "recipientMsisdn": "+821012345678",
  "payload": "예약 확인"
}
```

Java 25로 돌아가려면 현재 터미널에서 `sdk use java 25.0.5.0+2-ms`를 실행하세요. Java 8 환경에서 Maven 빌드는 확인했지만, 이 프로젝트에는 아직 테스트 코드가 없어 `mvn test`는 실제 테스트를 실행하지 않습니다.

## OpenRewrite 1차 변환

OpenRewrite 플러그인과 Jakarta/Spring/Hibernate 레시피는 별도 플러그인 의존성으로 선언되어 있습니다. 먼저 변경 예정 내역을 확인하고, 별도 브랜치에서 적용하세요.

이 작업공간에는 SDKMAN으로 Amazon Corretto 17 (`17.0.21.1.2-amzn`)도 설치했습니다. dry-run 전에 **현재 터미널에서만** Java 17로 전환하세요. 기본 Java 25 설정은 유지됩니다.

```bash
export JAVA_HOME=/usr/local/sdkman/candidates/java/17.0.21.1.2-amzn
export PATH="$JAVA_HOME/bin:$PATH"
hash -r
java -version
mvn -version
```

두 버전 확인 명령 모두 Java `17.0.21`을 표시하면 Rewrite를 실행합니다.

```bash
mvn rewrite:dryRun
# dry-run diff: target/rewrite/rewrite.patch
mvn rewrite:run
```

위 명령은 Java 17, Jakarta EE, Spring 6.2 계열, Hibernate 6.2 변환의 시작점입니다. Spring 7.x를 목표로 한다면 Spring 레시피/의존성의 목표 버전을 조정하고, 변환 이후 수동 검토와 테스트를 수행해야 합니다. 이 프로젝트의 Hibernate/JPA는 별도 실습 코드이므로 `persistence.xml`, 런타임 드라이버 및 모든 ORM 설정이 자동으로 운영 가능한 구성으로 바뀐다고 가정하지 마세요.

```bash
# dry-run 패치 확인
less target/rewrite/rewrite.patch

# 의존성과 코드가 변환된 이후 Java 17+로 빌드/테스트
mvn clean verify
```

## 자동 변환 뒤 직접 확인할 항목

- Spring 6에서 제거된 `AsyncRestTemplate`은 `LegacyAsyncGateway`에서 Java 17 `HttpClient.sendAsync`로 대체했습니다. 실제 서비스로 사용할 때는 연결/요청 제한시간과 예외 처리 정책을 추가로 검토하세요.
- `LegacyHibernateRepository`는 Hibernate 6 타입 지정 HQL 및 `createNativeQuery`를 사용합니다. DB별 SQL 차이와 결과 매핑/파라미터 바인딩은 통합 테스트로 확인하세요.
- `mybatis-spring` 1.3.x는 Spring 6 호환선이 아닙니다. Spring 6 목표는 3.0.x, Spring 7 목표는 4.x 계열 등 목표 프레임워크에 맞춰 직접 올리고 통합 테스트하세요.
- `javax` 이름을 가진 모든 패키지가 Jakarta로 옮겨지는 것은 아닙니다. 예를 들어 `javax.sql`은 Java SE API이므로 `jakarta.sql`로 바꾸면 안 됩니다. WAR의 Servlet API dependency scope, Servlet 컨테이너 버전, DB 드라이버와 MyBatis 동작도 별도로 확인하세요.
