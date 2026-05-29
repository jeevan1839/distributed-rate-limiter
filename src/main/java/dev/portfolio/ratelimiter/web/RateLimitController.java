package dev.portfolio.ratelimiter.web;

import dev.portfolio.ratelimiter.application.RateLimiterService;
import dev.portfolio.ratelimiter.domain.LimitDecision;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RateLimitController {
    private final RateLimiterService service;

    public RateLimitController(RateLimiterService service) {
        this.service = service;
    }

    @PostMapping("/limits/check")
    public LimitDecision check(@RequestBody @Valid LimitRequest request) {
        return service.check(request.tenantId(), request.route(), request.cost());
    }

    public record LimitRequest(@NotBlank String tenantId, @NotBlank String route, @Min(1) int cost) {
    }
}

