package com.streamnz.practised.service.decorator;

import com.streamnz.practised.model.dto.OutageEvent;
import com.streamnz.practised.service.strategy.DispatchStrategy;

/**
 * TelemetryDecorator adds monitoring capabilities to dispatch strategies
 * This implements the Decorator pattern to add cross-cutting concerns
 * without modifying the core strategy implementations
 * 
 * Decorator Pattern: Adds telemetry/monitoring functionality to any DispatchStrategy
 * 
 * @Author cheng hao
 * @Date 06/10/2025 12:20
 */
public class TelemetryDecorator implements DispatchStrategy {
    
    private final DispatchStrategy wrappedStrategy;
    
    public TelemetryDecorator(DispatchStrategy wrappedStrategy) {
        this.wrappedStrategy = wrappedStrategy;
    }
    
    @Override
    public String dispatch(OutageEvent outageEvent) {
        long startTime = System.currentTimeMillis();
        String result = null;
        boolean success = false;
        
        try {
            System.out.println("📊 TELEMETRY: Starting dispatch monitoring for " + 
                             wrappedStrategy.getStrategyName());
            
            // Execute the wrapped strategy
            result = wrappedStrategy.dispatch(outageEvent);
            success = true;
            
            System.out.println("✅ TELEMETRY: Dispatch completed successfully");
            
        } catch (Exception e) {
            System.err.println("❌ TELEMETRY: Dispatch failed with error: " + e.getMessage());
            throw e;
        } finally {
            // Record telemetry data
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;
            
            recordTelemetry(outageEvent, success, duration);
        }
        
        return result;
    }
    
    @Override
    public String getStrategyName() {
        return "TELEMETRY_" + wrappedStrategy.getStrategyName();
    }
    
    @Override
    public boolean canHandle(OutageEvent outageEvent) {
        return wrappedStrategy.canHandle(outageEvent);
    }
    
    /**
     * Record telemetry data for monitoring and analytics
     * @param outageEvent the outage event
     * @param success whether the dispatch was successful
     * @param duration execution time in milliseconds
     */
    private void recordTelemetry(OutageEvent outageEvent, boolean success, long duration) {
        System.out.println("📈 TELEMETRY DATA:");
        System.out.println("   - Event ID: " + outageEvent.getEventId());
        System.out.println("   - Strategy: " + wrappedStrategy.getStrategyName());
        System.out.println("   - Success: " + success);
        System.out.println("   - Duration: " + duration + "ms");
        System.out.println("   - Timestamp: " + System.currentTimeMillis());
        
        // In a real implementation, this would send data to monitoring systems
        // like Prometheus, CloudWatch, or custom telemetry services
    }
}
