package com.streamnz.practised.service.decorator;

import com.streamnz.practised.model.dto.OutageEvent;
import com.streamnz.practised.service.strategy.DispatchStrategy;

/**
 * RetryDecorator adds retry logic to dispatch strategies for resilience
 * This implements the Decorator pattern to add cross-cutting concerns
 * without modifying the core strategy implementations
 * 
 * Decorator Pattern: Adds retry functionality to any DispatchStrategy
 * 
 * @Author cheng hao
 * @Date 06/10/2025 12:25
 */
public class RetryDecorator implements DispatchStrategy {
    
    private final DispatchStrategy wrappedStrategy;
    private final int maxRetries;
    private final long retryDelayMs;
    
    public RetryDecorator(DispatchStrategy wrappedStrategy) {
        this(wrappedStrategy, 3, 1000); // Default: 3 retries, 1 second delay
    }
    
    public RetryDecorator(DispatchStrategy wrappedStrategy, int maxRetries, long retryDelayMs) {
        this.wrappedStrategy = wrappedStrategy;
        this.maxRetries = maxRetries;
        this.retryDelayMs = retryDelayMs;
    }
    
    @Override
    public String dispatch(OutageEvent outageEvent) {
        Exception lastException = null;
        
        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                System.out.println("🔄 RETRY: Attempt " + attempt + "/" + maxRetries + 
                                 " for " + wrappedStrategy.getStrategyName());
                
                String result = wrappedStrategy.dispatch(outageEvent);
                
                if (attempt > 1) {
                    System.out.println("✅ RETRY: Success on attempt " + attempt);
                }
                
                return result;
                
            } catch (Exception e) {
                lastException = e;
                System.err.println("❌ RETRY: Attempt " + attempt + " failed: " + e.getMessage());
                
                if (attempt < maxRetries) {
                    System.out.println("⏳ RETRY: Waiting " + retryDelayMs + "ms before next attempt...");
                    try {
                        Thread.sleep(retryDelayMs);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException("Retry interrupted", ie);
                    }
                }
            }
        }
        
        // All retries failed
        System.err.println("💥 RETRY: All " + maxRetries + " attempts failed for " + 
                         wrappedStrategy.getStrategyName());
        throw new RuntimeException("Dispatch failed after " + maxRetries + " attempts", lastException);
    }
    
    @Override
    public String getStrategyName() {
        return "RETRY_" + wrappedStrategy.getStrategyName();
    }
    
    @Override
    public boolean canHandle(OutageEvent outageEvent) {
        return wrappedStrategy.canHandle(outageEvent);
    }
}
