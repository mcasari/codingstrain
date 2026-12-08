// ❌ CORS sprinkled on every controller
@RestController
@CrossOrigin(origins = "http://localhost:3000")
class OrderController {
    @GetMapping("/orders")
    List<Order> list() { return orders.findAll(); }
}

// ✅ One global policy via WebMvcConfigurer
@Configuration
class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
            .allowedOrigins("http://localhost:3000")
            .allowedMethods("GET", "POST", "PUT", "DELETE")
            .allowCredentials(true);
    }
}
