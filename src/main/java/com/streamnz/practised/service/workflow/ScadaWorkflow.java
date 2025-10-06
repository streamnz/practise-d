package com.streamnz.practised.service.workflow;

import com.streamnz.practised.WorkflowType;
import com.streamnz.practised.model.dto.OutageEvent;
import com.streamnz.practised.service.outage.OutageService;
import com.streamnz.practised.service.priority.OutagePriorityFactory;
import com.streamnz.practised.service.strategy.DispatchStrategy;
import com.streamnz.practised.service.strategy.DispatchStrategyFactory;
import com.streamnz.practised.service.workflow.template.OutageWorkflowTemplate;
import org.springframework.stereotype.Service;

/**
 * ScadaWorkflow handles outage events from SCADA systems
 * This implements the Template Method pattern, providing specific implementations
 * for the abstract methods defined in OutageWorkflowTemplate
 * 
 * Template Method Pattern: Concrete implementation of the outage workflow template
 * 
 * @Author cheng hao
 * @Date 06/10/2025 11:38
 */
@Service
@WorkflowType("SCADA")
public class ScadaWorkflow extends OutageWorkflowTemplate {

    private final OutagePriorityFactory priorityFactory;
    private final DispatchStrategyFactory strategyFactory;

    public ScadaWorkflow(OutageService outageService, 
                        OutagePriorityFactory outagePriorityFactory,
                        DispatchStrategyFactory strategyFactory) {
        super(outageService);
        this.priorityFactory = outagePriorityFactory;
        this.strategyFactory = strategyFactory;
    }

    @Override
    protected void notifyStakeholders(OutageEvent outageEvent) {
        System.out.println("📢 NOTIFICATION: Notifying stakeholders for SCADA event " + 
                         outageEvent.getEventId());
        
        // Determine notification method based on priority
        if (outageEvent.getPriority() >= 4) {
            System.out.println("   - High priority: Sending immediate SMS and email alerts");
            System.out.println("   - Notifying: Operations Manager, Field Supervisor, Customer Service");
        } else if (outageEvent.getPriority() >= 2) {
            System.out.println("   - Medium priority: Sending email notifications");
            System.out.println("   - Notifying: Operations Manager, Field Supervisor");
        } else {
            System.out.println("   - Low priority: Logging for daily report");
        }
    }

    @Override
    protected void pickStrategy(OutageEvent outageEvent) {
        System.out.println("🎯 STRATEGY SELECTION: Choosing dispatch strategy for SCADA event " + 
                         outageEvent.getEventId());
        
        // Use the factory to create and execute the appropriate strategy
        DispatchStrategy strategy = strategyFactory.createStrategy(outageEvent);
        
        try {
            String result = strategy.dispatch(outageEvent);
            System.out.println("✅ STRATEGY EXECUTION: " + result);
        } catch (Exception e) {
            System.err.println("❌ STRATEGY EXECUTION FAILED: " + e.getMessage());
            throw new RuntimeException("Failed to execute dispatch strategy", e);
        }
    }

    @Override
    protected void computePriority(OutageEvent outageEvent) {
        System.out.println("📊 PRIORITY COMPUTATION: Computing priority for SCADA event " + 
                         outageEvent.getEventId());
        
        int priority = priorityFactory.computePriority(outageEvent);
        outageEvent.setPriority(priority);
        
        System.out.println("📊 PRIORITY RESULT: Event " + outageEvent.getEventId() + 
                         " assigned priority " + priority + "/5");
    }

    @Override
    protected void checkOutageEvent(OutageEvent outageEvent) {
        System.out.println("✅ VALIDATION: Validating SCADA outage event " + outageEvent.getEventId());
        
        // Validate required fields
        if (outageEvent.getEventId() == null || outageEvent.getEventId().trim().isEmpty()) {
            throw new IllegalArgumentException("Event ID cannot be null or empty");
        }
        
        if (outageEvent.getSourceSystem() == null || !outageEvent.getSourceSystem().equals("SCADA")) {
            throw new IllegalArgumentException("Invalid source system for SCADA workflow");
        }
        
        if (outageEvent.getLocation() == null || outageEvent.getLocation().trim().isEmpty()) {
            throw new IllegalArgumentException("Location cannot be null or empty");
        }
        
        if (outageEvent.getAffectedCustomers() < 0) {
            throw new IllegalArgumentException("Affected customers cannot be negative");
        }
        
        if (outageEvent.getStormLevel() < 0 || outageEvent.getStormLevel() > 10) {
            throw new IllegalArgumentException("Storm level must be between 0 and 10");
        }
        
        System.out.println("✅ VALIDATION: SCADA event " + outageEvent.getEventId() + " is valid");
    }
}
