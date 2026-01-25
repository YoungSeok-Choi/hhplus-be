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

    var DEFAULT_ZERO_VALUE = 0L

    /** status-based test (입력에 대한 결괏값이 기대한 바와 같은가?) */

    // Retrieve
    @Test fun `getPointByUserId - when user has no existing record, returns 0 point`() {}

    @Test fun `getPointByUserId - when user has existing record, returns stored point`() {}

    @Test fun `getPointUsageHistoriesByUserId - when user has no histories, returns empty list`() {}

    @Test fun `getPointUsageHistoriesByUserId - returns all histories for given userId`() {}

    // Usage(Point)
    @Test fun `usePoint - decrease user point by amount  `() {}

    @Test fun `usePoint - records USE history with correct amount and timestamp`() {}

    @Test fun `usePoint - rejects amount less than or equal to 0`() {}

    @Test fun `userPoint - when insufficient, does not create history`() {}

    @Test fun `userPoint - throws when amount exceed remaining point and keeps point unchanged`() {}

    // Refill(Point)
    @Test fun `refillPoint - rejects amount less than or equal to 0`() {}
    @Test fun `refillPoint - increases user point by amount`() {}
    @Test fun `refillPoint - records CHARGE history with correct amount and timestamp`() {}

    /** Characterize Test (함수가 정해진 시나리오 대로 동작하는가?) */
    @Test
    fun `(Characterization) - getPointByUserId calls userPointTable selectById exactly once`() {}

    @Test
    fun `(Characterization) - getPointUsageHistoriesByUserId calls pointHistoryTable selectAllByUserId exactly once`() {}

    @Test
    fun `(Characterization) - usePoint when insufficient does not call insertOrUpdate and does not insert history`() {}

    @Test
    fun `(Characterization) - usePoint when invalid amount does not write point nor history`() {}

    @Test
    fun `(Characterization) - usePoint reads current point then writes updated point then insert USE history`() {}

    @Test
    fun `(Characterization) - refillPoint reads current point then writes updated point then inserts CHARGE history`() {}

    @Test fun `(Characterization) - when invalid amount does not write point nor history`() {}
}
