package dev.portfolio.ratelimiter.application;

import dev.portfolio.ratelimiter.domain.BucketState;
import dev.portfolio.ratelimiter.domain.LimitDecision;
import dev.portfolio.ratelimiter.domain.RateLimitPolicy;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class RateLimiterService {
    private final PolicyRepository policyRepository;
    private final BucketStore bucketStore;
    private final Clock clock;

    public RateLimiterService(PolicyRepository policyRepository, BucketStore bucketStore, Clock clock) {
        this.policyRepository = policyRepository;
        this.bucketStore = bucketStore;
        this.clock = clock;
    }

    public LimitDecision check(String tenantId, String route, int cost) {
        if (cost <= 0) {
            throw new IllegalArgumentException("cost must be positive");
        }
        RateLimitPolicy policy = policyRepository.policyFor(tenantId, route);
        Instant now = clock.instant();
        String key = tenantId + ":" + route;
        AtomicReference<LimitDecision> decision = new AtomicReference<>();

        bucketStore.update(key, current -> {
            BucketState refilled = refill(current, policy, now);
            if (refilled.tokens() < cost) {
                decision.set(new LimitDecision(false, refilled.tokens(), policy.refillPeriod().toMillis()));
                return refilled;
            }
            BucketState consumed = new BucketState(refilled.tokens() - cost, now);
            decision.set(new LimitDecision(true, consumed.tokens(), 0));
            return consumed;
        });

        return decision.get();
    }

    private BucketState refill(BucketState current, RateLimitPolicy policy, Instant now) {
        if (current == null) {
            return new BucketState(policy.capacity(), now);
        }
        long elapsedPeriods = Duration.between(current.lastRefillAt(), now).toMillis() / policy.refillPeriod().toMillis();
        if (elapsedPeriods <= 0) {
            return current;
        }
        int replenished = Math.min(policy.capacity(), current.tokens() + (int) elapsedPeriods * policy.refillTokens());
        return new BucketState(replenished, now);
    }
}
