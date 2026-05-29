package dev.portfolio.ratelimiter.domain;

import java.time.Instant;

public record BucketState(int tokens, Instant lastRefillAt) {
}

