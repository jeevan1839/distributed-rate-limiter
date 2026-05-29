package dev.portfolio.ratelimiter.adapters;

import dev.portfolio.ratelimiter.application.BucketStore;
import dev.portfolio.ratelimiter.domain.BucketState;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.UnaryOperator;

@Repository
public class InMemoryBucketStore implements BucketStore {
    private final Map<String, BucketState> buckets = new ConcurrentHashMap<>();

    @Override
    public BucketState update(String key, UnaryOperator<BucketState> mutation) {
        return buckets.compute(key, (ignored, current) -> mutation.apply(current));
    }
}

