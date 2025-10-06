package com.streamnz.practised.service.strategy.impl;

import com.streamnz.practised.model.dto.OutageEvent;
import com.streamnz.practised.service.strategy.DispatchStrategy;
import org.springframework.stereotype.Component;

/**
 * UrbanCriticalStrategy handles urban outages with critical customers
 * This strategy prioritizes immediate response and high-priority crew dispatch
 * 
 * Strategy Pattern: Concrete implementation for urban critical scenarios
 * 
 * @Author cheng hao
 * @Date 06/10/2025 12:05
 */
@Component
public class UrbanCriticalStrategy implements DispatchStrategy {
    
    private static final String STRATEGY_NAME = "URBAN_CRITICAL";
    
    @Override
    public String dispatch(OutageEvent outageEvent) {
        // Urban critical strategy: immediate response with high-priority crews
        System.out.println("🚨 URBAN CRITICAL DISPATCH: Immediate high-priority crew dispatch");
        System.out.println("   - Event ID: " + outageEvent.getEventId());
        System.out.println("   - Location: " + outageEvent.getLocation());
        System.out.println("   - Affected Customers: " + outageEvent.getAffectedCustomers());
        System.out.println("   - Priority: " + outageEvent.getPriority());
        
        // Simulate dispatch logic
        String dispatchMessage = String.format(
            "URBAN CRITICAL: Dispatched high-priority crew to %s for event %s. " +
            "Estimated response time: 15 minutes. Affected customers: %d",
            outageEvent.getLocation(),
            outageEvent.getEventId(),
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
        // Can handle urban outages with critical customers
        return "URBAN".equalsIgnoreCase(outageEvent.getFeederType()) && 
               outageEvent.isCritical();
    }
}
