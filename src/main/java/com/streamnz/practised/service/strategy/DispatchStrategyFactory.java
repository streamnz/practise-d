package com.streamnz.practised.service.strategy;

import com.streamnz.practised.model.dto.OutageEvent;
import com.streamnz.practised.service.decorator.RetryDecorator;
import com.streamnz.practised.service.decorator.TelemetryDecorator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * DispatchStrategyFactory manages strategy selection and decoration
 * This implements the Factory pattern to encapsulate the logic of selecting
 * the right strategy and applying decorators based on the outage event
 * 
 * Factory Pattern: Creates and configures the appropriate dispatch strategy
 * Decorator Pattern: Applies telemetry and retry decorators to strategies
 * 
 * @Author cheng hao
 * @Date 06/10/2025 12:30
 */
@Component
public class DispatchStrategyFactory {
    
    private final List<DispatchStrategy> strategies;
    
    @Autowired
    public DispatchStrategyFactory(List<DispatchStrategy> strategies) {
        this.strategies = strategies;
    }
    
    /**
     * Create and configure the appropriate dispatch strategy for the given outage event
     * The strategy is decorated with telemetry and retry capabilities
     * 
     * @param outageEvent the outage event to process
     * @return decorated dispatch strategy
     */
    public DispatchStrategy createStrategy(OutageEvent outageEvent) {
        // Find the appropriate strategy
        DispatchStrategy baseStrategy = selectStrategy(outageEvent);
        
        // Apply decorators in the correct order
        // Retry decorator wraps the base strategy
        DispatchStrategy retryStrategy = new RetryDecorator(baseStrategy);
        
        // Telemetry decorator wraps the retry strategy
        DispatchStrategy telemetryStrategy = new TelemetryDecorator(retryStrategy);
        
        System.out.println("🏭 FACTORY: Created strategy chain: " + 
                         baseStrategy.getStrategyName() + " -> RETRY -> TELEMETRY");
        
        return telemetryStrategy;
    }
    
    /**
     * Select the appropriate strategy based on outage event characteristics
     * 
     * @param outageEvent the outage event to analyze
     * @return the most appropriate strategy
     */
    private DispatchStrategy selectStrategy(OutageEvent outageEvent) {
        // Check strategies in order of specificity
        for (DispatchStrategy strategy : strategies) {
            if (strategy.canHandle(outageEvent)) {
                System.out.println("🎯 FACTORY: Selected strategy: " + strategy.getStrategyName() + 
                                 " for event " + outageEvent.getEventId());
                return strategy;
            }
        }
        
        // Fallback to standard strategy (should always be available)
        DispatchStrategy standardStrategy = strategies.stream()
            .filter(s -> "STANDARD".equals(s.getStrategyName()))
            .findFirst()
            .orElseThrow(() -> new IllegalStateException("No standard strategy found"));
        
        System.out.println("🎯 FACTORY: Using fallback standard strategy for event " + 
                         outageEvent.getEventId());
        
        return standardStrategy;
    }
    
    /**
     * Get all available strategies (for debugging/testing purposes)
     * 
     * @return list of all available strategies
     */
    public List<DispatchStrategy> getAllStrategies() {
        return strategies;
    }
}
