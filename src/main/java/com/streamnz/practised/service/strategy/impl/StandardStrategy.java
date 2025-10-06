package com.streamnz.practised.service.strategy.impl;

import com.streamnz.practised.model.dto.OutageEvent;
import com.streamnz.practised.service.strategy.DispatchStrategy;
import org.springframework.stereotype.Component;

/**
 * StandardStrategy handles regular outages that don't require special handling
 * This is the default strategy for most outage scenarios
 * 
 * Strategy Pattern: Concrete implementation for standard outage scenarios
 * 
 * @Author cheng hao
 * @Date 06/10/2025 12:15
 */
@Component
public class StandardStrategy implements DispatchStrategy {
    
    private static final String STRATEGY_NAME = "STANDARD";
    
    @Override
    public String dispatch(OutageEvent outageEvent) {
        // Standard strategy: regular crew dispatch based on priority
        System.out.println("🔧 STANDARD DISPATCH: Regular crew deployment");
        System.out.println("   - Event ID: " + outageEvent.getEventId());
        System.out.println("   - Priority: " + outageEvent.getPriority());
        System.out.println("   - Location: " + outageEvent.getLocation());
        System.out.println("   - Affected Customers: " + outageEvent.getAffectedCustomers());
        
        // Determine crew type based on priority
        String crewType = determineCrewType(outageEvent.getPriority());
        int estimatedTime = calculateEstimatedTime(outageEvent.getPriority());
        
        String dispatchMessage = String.format(
            "STANDARD: Dispatched %s to %s for event %s. " +
            "Priority: %d/5. Estimated response time: %d minutes. Affected customers: %d",
            crewType,
            outageEvent.getLocation(),
            outageEvent.getEventId(),
            outageEvent.getPriority(),
            estimatedTime,
            outageEvent.getAffectedCustomers()
        );
        
        // Set the strategy used in the event
        outageEvent.setDispatchStrategy(STRATEGY_NAME);
        
        return dispatchMessage;
    }
    
    @Override
    public String getStrategyName() {
        return STRATEGY_NAME;
    }
    
    @Override
    public boolean canHandle(OutageEvent outageEvent) {
        // Can handle any outage that doesn't match other specific strategies
        // This is the fallback strategy
        return true;
    }
    
    /**
     * Determine crew type based on priority level
     * @param priority priority level (1-5)
     * @return crew type description
     */
    private String determineCrewType(int priority) {
        if (priority >= 4) {
            return "priority crew";
        } else if (priority >= 2) {
            return "standard crew";
        } else {
            return "maintenance crew";
        }
    }
    
    /**
     * Calculate estimated response time based on priority
     * @param priority priority level (1-5)
     * @return estimated response time in minutes
     */
    private int calculateEstimatedTime(int priority) {
        if (priority >= 4) {
            return 25; // High priority
        } else if (priority >= 2) {
            return 40; // Medium priority
        } else {
            return 60; // Low priority
        }
    }
}
