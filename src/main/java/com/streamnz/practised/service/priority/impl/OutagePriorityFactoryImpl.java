package com.streamnz.practised.service.priority.impl;

import com.streamnz.practised.model.dto.OutageEvent;
import com.streamnz.practised.service.priority.OutagePriorityFactory;
import org.springframework.stereotype.Component;

/**
 * OutagePriorityFactoryImpl implements the priority computation logic
 * This factory uses business rules to determine outage priority based on
 * various factors like critical customers, storm severity, affected customers, etc.
 * 
 * @Author cheng hao
 * @Date 06/10/2025 12:35
 */
@Component
public class OutagePriorityFactoryImpl implements OutagePriorityFactory {
    
    @Override
    public int computePriority(OutageEvent outageEvent) {
        int priority = 1; // Start with lowest priority
        
        // Factor 1: Critical customers (highest impact)
        if (outageEvent.isCritical()) {
            priority += 2;
            System.out.println("📊 PRIORITY: +2 for critical customers");
        }
        
        // Factor 2: Storm severity
        if (outageEvent.getStormLevel() >= 8) {
            priority += 2;
            System.out.println("📊 PRIORITY: +2 for severe storm (level " + outageEvent.getStormLevel() + ")");
        } else if (outageEvent.getStormLevel() >= 5) {
            priority += 1;
            System.out.println("📊 PRIORITY: +1 for moderate storm (level " + outageEvent.getStormLevel() + ")");
        }
        
        // Factor 3: Number of affected customers
        if (outageEvent.getAffectedCustomers() >= 1000) {
            priority += 1;
            System.out.println("📊 PRIORITY: +1 for large customer impact (" + outageEvent.getAffectedCustomers() + " customers)");
        } else if (outageEvent.getAffectedCustomers() >= 100) {
            priority += 0; // No additional priority for medium impact
        }
        
        // Factor 4: Feeder type (urban vs rural)
        if ("URBAN".equalsIgnoreCase(outageEvent.getFeederType())) {
            priority += 1;
            System.out.println("📊 PRIORITY: +1 for urban feeder");
        }
        
        // Factor 5: Source system reliability
        if ("SCADA".equalsIgnoreCase(outageEvent.getSourceSystem())) {
            priority += 1;
            System.out.println("📊 PRIORITY: +1 for SCADA source (high reliability)");
        }
        
        // Ensure priority is within valid range (1-5)
        priority = Math.min(priority, 5);
        priority = Math.max(priority, 1);
        
        System.out.println("📊 PRIORITY: Final priority level: " + priority + "/5 for event " + 
                         outageEvent.getEventId());
        
        return priority;
    }
}
