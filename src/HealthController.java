class HealthController {
  @GetMapping("/actuator/health")
  Map<String,String> health() { return Map.of("status", "UP"); }
}
