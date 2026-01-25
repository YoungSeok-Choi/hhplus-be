package io.hhplus.tdd.point

import io.hhplus.tdd.database.UserPointTable
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

/**
 * Spring Boot관련하여 배운 점 다 적기
 * 1. src/main하위의 비즈니스 코드의 경로와 테스트 코드 클래스의 경로가 같다면 (src/test/..) 동일한 경로의 코드들은 별도의 import를 거치지 않아도
 * 사용할 수 있음.
 * 2. @SpringBootTest Annotation이 붙은 테스트는 컨테이너를 전체 띄워서 의존성 주입등이 해결 된 채로 테스트가 실행되는 구조다. (반대로 전체를
 * Mocking해서 사용하는 경우도 있다.)
 * 3. gradlew는 스프링 프로젝트 관련한 빌드, 테스트, 기타 등등 유틸리티 동잘들을 전부 해주는 통합 툴이다. Java, Kotlin언어에 따라 별도의 설정 파일로
 * 세부사항 (의존성, 의존성 별 디테일한 동작 등)을 제어한다.
 */

/**
 * Test작성 관련하여 배운 점 다 적기
 * 1. 테스트는 동작 이후 상태를 검증하는 테스트가 있고, 함수의 계약 이행 여부를 검증하는 테스트가 존재한다.. 특히 계약 이행 여부를 검증하는 테스트는 기존 레거시 코드를
 * 리팩토링 하는데에 도음이 꽤나 될 것으로 보인다.
 */
@SpringBootTest
class PointServiceTest
@Autowired
constructor(private var userPointTable: UserPointTable, private var pointSvc: PointService) {

    /** API SPEC */
    // GET /point/{id} : 포인트를 조회한다.
    // GET /point/{id}/histories : 포인트 내역을 조회한다.
    // PATCH /point/{id}/use : 포인트를 사용한다. (잔고가 부족할 경우, 포인트 사용은 실패하여야 합니다.)
    // PATCH  /point/{id}/charge : 포인트를 충전한다.

    /** status-based test (입력에 대한 결괏값이 기대한 바와 같은가?) */
    @Test
    fun `Throws Exception When given negative ID value`() {
        // given

    }

    @Test fun `Throws Exception When retrieved point is negative`() {}

    @Test fun `Throws Exception When given negative History Id`() {}

    @Test fun `Throws Exception when remain point less than input point to use`() {}

    @Test fun `Throw Exception When Charge value is negative`() {}

    @Test fun `UserPoint After Charge Total User Point should Same Charge + remain`() {}

    @Test fun `Cannot refill negative point`() {}

    /** Characterize Test (함수가 정해진 시나리오 대로 동작하는가?) */
    @Test
    fun `If Valid User Exists And has affordable amounts of point then uses points that user wants`() {}
}

/**
 * 앞으로의 백엔드 개발은.
 *
 * 서비스를 운용함에 따라서 발생하는 코드의 변경과, 그 코드변경에 따른 부수효과. 그리고 새롭게 작업한 코드가 올바르다는 것을 검증할 수 있는가? 검증할 수 있다면 얼마나 적은
 * 비용으로 검증하고 있는가? ...을!! 최적화 하는것을 지향하는 식으로 개발이 되어야 할 것이다. (이걸 보장해주는 전문성을 쌓아야 할 것이다...)
 *
 * 근데... 어떻게 계약한대로 움직일지를 명세하고, 어떤 동작을 해서 결과가 무엇이다를 명세한다면.. 실제 코드 구현을 AI가 해야하는것 아닌가..?
 *
 * (비즈니스를 구현하고,, CRUD하는건 단연하다 전제를 하기에 언급하지 않는다)
 */

/** 앞으로의 프론트엔드 개발은 */

/** 앞으로의 인프라 환경 개발은. */

/** 정보보안은,,, */
