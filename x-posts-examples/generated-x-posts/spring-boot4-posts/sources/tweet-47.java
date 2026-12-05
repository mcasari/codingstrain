// ❌ Boot 3 — these starters are gone in Boot 4
// spring-boot-starter-session-hazelcast
// spring-boot-starter-session-data-mongodb

// ✅ Still first-class in Boot 4
// spring-boot-starter-session-data-redis
// spring-boot-starter-session-jdbc
# application.yml — Redis sessions
spring:
  session:
    store-type: redis
  data:
    redis:
      host: localhost
# Hazelcast / MongoDB: vendor Spring Session module
