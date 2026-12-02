# ❌ Boot 3 habits that break on Boot 4
# spring-boot-starter-web          → use starter-webmvc
# com.fasterxml.jackson.*          → tools.jackson.* (Jackson 3)
# @MockBean / TestRestTemplate     → @MockitoBean / RestTestClient
# flyway-core alone                → spring-boot-starter-flyway

# ✅ Upgrade checklist
# 1) Java 17+ (21/25 recommended)
# 2) Rename starters (web → webmvc, …)
# 3) Jackson 3 (JsonMapper)
# 4) Add tech starters (flyway, restclient, otel)
# 5) Run spring-boot-properties-migrator
# 6) Retarget tests to RestTestClient
