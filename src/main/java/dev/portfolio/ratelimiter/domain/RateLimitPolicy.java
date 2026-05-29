package dev.portfolio.ratelimiter.domain;

import java.time.Duration;

public record RateLimitPolicy(int capacity, int refillTokens, Duration refillPeriod) {
    public RateLimitPolicy {
        if (capacity <= 0 || refillTokens <= 0 || refillPeriod.isZero() || refillPeriod.isNegative()) {
            throw new IllegalArgumentException("invalid rate limit policy");
        }
    }
}

