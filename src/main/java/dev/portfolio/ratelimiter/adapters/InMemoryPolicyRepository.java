package dev.portfolio.ratelimiter.adapters;

import dev.portfolio.ratelimiter.application.PolicyRepository;
import dev.portfolio.ratelimiter.domain.RateLimitPolicy;
import org.springframework.stereotype.Repository;

import java.time.Duration;
import java.util.Map;

@Repository
public class InMemoryPolicyRepository implements PolicyRepository {
    private final Map<String, RateLimitPolicy> policies = Map.of(
            "gold:/checkout", new RateLimitPolicy(100, 50, Duration.ofMinutes(1)),
            "free:/checkout", new RateLimitPolicy(10, 5, Duration.ofMinutes(1))
    );

    @Override
    public RateLimitPolicy policyFor(String tenantId, String route) {
        return policies.getOrDefault(tenantId + ":" + route, new RateLimitPolicy(30, 15, Duration.ofMinutes(1)));
    }
}

