package dev.portfolio.ratelimiter.application;

import dev.portfolio.ratelimiter.domain.BucketState;

import java.util.function.UnaryOperator;

public interface BucketStore {
    BucketState update(String key, UnaryOperator<BucketState> mutation);
}

