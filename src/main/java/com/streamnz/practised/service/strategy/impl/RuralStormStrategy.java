package com.streamnz.practised.service.strategy.impl;

import com.streamnz.practised.model.dto.OutageEvent;
import com.streamnz.practised.service.strategy.DispatchStrategy;
import org.springframework.stereotype.Component;

/**
 * RuralStormStrategy handles rural outages during storm conditions
 * This strategy considers storm severity and deploys specialized storm response teams
 * 
 * Strategy Pattern: Concrete implementation for rural storm scenarios
 * 
 * @Author cheng hao
 * @Date 06/10/2025 12:10
 */
@Component
public class RuralStormStrategy implements DispatchStrategy {
    
    private static final String STRATEGY_NAME = "RURAL_STORM";
    
    @Override
    public String dispatch(OutageEvent outageEvent) {
        // Rural storm strategy: specialized storm response based on severity
        System.out.println("⛈️ RURAL STORM DISPATCH: Storm response team deployment");
        System.out.println("   - Event ID: " + outageEvent.getEventId());
        System.out.println("   - Storm Level: " + outageEvent.getStormLevel());
        System.out.println("   - Location: " + outageEvent.getLocation());
        System.out.println("   - Affected Customers: " + outageEvent.getAffectedCustomers());
        
        // Determine response based on storm severity
        String responseType = determineResponseType(outageEvent.getStormLevel());
        int estimatedTime = calculateEstimatedTime(outageEvent.getStormLevel());
        
        String dispatchMessage = String.format(
            "RURAL STORM: Deployed %s to %s for event %s. " +
            "Storm level: %d/10. Estimated response time: %d minutes. Affected customers: %d",
            responseType,
            outageEvent.getLocation(),
            outageEvent.getEventId(),
            outageEvent.getStormLevel(),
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
        // Can handle rural outages with storm conditions
        return "RURAL".equalsIgnoreCase(outageEvent.getFeederType()) && 
               outageEvent.getStormLevel() > 3;
    }
    
    /**
     * Determine response type based on storm severity
     * @param stormLevel storm severity level (0-10)
     * @return response type description
     */
    private String determineResponseType(int stormLevel) {
        if (stormLevel >= 8) {
            return "emergency storm response team with backup crews";
        } else if (stormLevel >= 5) {
            return "storm response team";
        } else {
            return "standard rural crew";
        }
    }
    
    /**
     * Calculate estimated response time based on storm severity
     * @param stormLevel storm severity level (0-10)
     * @return estimated response time in minutes
     */
    private int calculateEstimatedTime(int stormLevel) {
        if (stormLevel >= 8) {
            return 45; // Severe storm conditions
        } else if (stormLevel >= 5) {
            return 30; // Moderate storm conditions
        } else {
            return 20; // Light storm conditions
        }
    }
}
