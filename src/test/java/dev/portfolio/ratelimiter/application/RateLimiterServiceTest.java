package dev.portfolio.ratelimiter.application;

import dev.portfolio.ratelimiter.adapters.InMemoryBucketStore;
import dev.portfolio.ratelimiter.domain.RateLimitPolicy;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;

import static org.assertj.core.api.Assertions.assertThat;

class RateLimiterServiceTest {
    @Test
    void rejectsWhenBucketIsExhausted() {
        RateLimiterService service = new RateLimiterService(
                (tenantId, route) -> new RateLimitPolicy(2, 2, Duration.ofMinutes(1)),
                new InMemoryBucketStore(),
                Clock.fixed(Instant.parse("2026-01-01T00:00:00Z"), ZoneOffset.UTC)
        );

        assertThat(service.check("free", "/checkout", 1).allowed()).isTrue();
        assertThat(service.check("free", "/checkout", 1).allowed()).isTrue();
        assertThat(service.check("free", "/checkout", 1).allowed()).isFalse();
    }
}

