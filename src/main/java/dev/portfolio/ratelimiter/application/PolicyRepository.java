package dev.portfolio.ratelimiter.application;

import dev.portfolio.ratelimiter.domain.RateLimitPolicy;

public interface PolicyRepository {
    RateLimitPolicy policyFor(String tenantId, String route);
}

