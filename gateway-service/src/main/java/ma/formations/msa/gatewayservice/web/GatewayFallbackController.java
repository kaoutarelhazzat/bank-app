package ma.formations.msa.gatewayservice.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class GatewayFallbackController {

    @GetMapping("/fallback")
    public Map<String, Object> fallback() {
        return Map.of(
                "message", "Gateway Circuit Breaker activated",
                "status", "fallback"
        );
    }
}
