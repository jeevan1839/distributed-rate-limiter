package dev.portfolio.ratelimiter.domain;

public record LimitDecision(boolean allowed, int remainingTokens, long retryAfterMillis) {
}

