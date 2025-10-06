package com.streamnz.practised.service.priority;

import com.streamnz.practised.model.dto.OutageEvent;

/**
 * OutagePriorityFactory computes priority levels for outage events
 * This factory encapsulates the business logic for determining outage priority
 * based on various factors like critical customers, storm severity, etc.
 * 
 * @Author cheng hao
 * @Date 06/10/2025 11:42
 */
public interface OutagePriorityFactory {
    
    /**
     * Compute priority level for the given outage event
     * @param outageEvent the outage event to analyze
     * @return priority level (1-5, where 5 is highest priority)
     */
    int computePriority(OutageEvent outageEvent);
}
