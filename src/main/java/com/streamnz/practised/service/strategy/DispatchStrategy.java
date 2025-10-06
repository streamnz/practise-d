package com.streamnz.practised.service.strategy;

import com.streamnz.practised.model.dto.OutageEvent;

/**
 * DispatchStrategy interface defines the contract for different dispatch behaviors
 * This implements the Strategy pattern, allowing different dispatch algorithms
 * to be selected at runtime based on outage characteristics
 * 
 * Strategy Pattern: Encapsulates algorithms and makes them interchangeable
 * 
 * @Author cheng hao
 * @Date 06/10/2025 12:00
 */
public interface DispatchStrategy {
    
    /**
     * Execute the dispatch strategy for the given outage event
     * @param outageEvent the outage event to dispatch
     * @return dispatch result message
     */
    String dispatch(OutageEvent outageEvent);
    
    /**
     * Get the strategy name for identification
     * @return strategy name
     */
    String getStrategyName();
    
    /**
     * Check if this strategy can handle the given outage event
     * @param outageEvent the outage event to check
     * @return true if this strategy can handle the event
     */
    boolean canHandle(OutageEvent outageEvent);
}
