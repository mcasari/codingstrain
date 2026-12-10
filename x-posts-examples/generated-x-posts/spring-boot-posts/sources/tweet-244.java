// ❌ Fixed port — clashes in CI / parallel suites
@SpringBootTest(webEnvironment = DEFINED_PORT) // server.port=8080
class OrderApiTest {
    RestClient client = RestClient.create("http://localhost:8080");
}

// ✅ RANDOM_PORT + @LocalServerPort
@SpringBootTest(webEnvironment = RANDOM_PORT)
class OrderApiTest {
    @LocalServerPort int port;
    @Autowired TestRestTemplate http;

    @Test
    void listsOrders() {
        var res = http.getForEntity(
            "http://localhost:" + port + "/orders", Order[].class);
        assertThat(res.getStatusCode().is2xxSuccessful()).isTrue();
    }
}
