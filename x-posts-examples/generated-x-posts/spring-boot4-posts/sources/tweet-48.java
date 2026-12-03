// ❌ Spock specs — Boot 4.0 no longer integrates them
// class PricingSpec extends Specification {
//     def "VIP discount"() { ... }
// }

// ✅ Boot 4.0 default stack — JUnit 5 + AssertJ
@SpringBootTest
class PricingServiceTest {
    @Autowired PricingService pricing;
    @Test
    void discounts() {
        assertThat(pricing.discount(100, "VIP"))
            .isEqualByComparingTo("90.00");
    }
}
// spring-boot-starter-webmvc-test
// Boot 4.1+: Spock 2.4-groovy-5.0 support restored
