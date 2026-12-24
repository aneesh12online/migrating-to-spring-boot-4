package com.example.features;

import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.resilience.annotation.ConcurrencyLimit;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.stereotype.Component;

@Component
public class FlakyGateway {
    private final AtomicInteger calls = new AtomicInteger();

    /** Fails twice, succeeds on the third attempt. */
    @Retryable(maxRetries = 3, delay = 10)
    public String call() {
        if (calls.incrementAndGet() < 3) {
            throw new IllegalStateException("temporary failure #" + calls.get());
        }
        return "ok after " + calls.get() + " calls";
    }

    @ConcurrencyLimit(2)
    public String limited() throws InterruptedException {
        Thread.sleep(50);
        return "done";
    }

    public int calls() { return calls.get(); }
}
