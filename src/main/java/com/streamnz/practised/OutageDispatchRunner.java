package com.streamnz.practised;

import com.streamnz.practised.model.dto.OutageEvent;
import com.streamnz.practised.service.workflow.OutageWorkflowFactory;
import com.streamnz.practised.service.workflow.OutageWorkFlow;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.Instant;

/**
 * OutageDispatchRunner demonstrates the complete outage dispatch workflow
 * This runner showcases all four design patterns working together:
 * - Template Method: Fixed workflow steps
 * - Strategy: Different dispatch behaviors  
 * - Factory: Strategy selection and creation
 * - Decorator: Cross-cutting concerns (telemetry, retry)
 * 
 * @Author cheng hao
 * @Date 06/10/2025 12:45
 */
@Component
public class OutageDispatchRunner implements CommandLineRunner {

    @Autowired
    private OutageWorkflowFactory workflowFactory;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n" + "=".repeat(100));
        System.out.println("🏭 VECTOR POWER DISTRIBUTION - OUTAGE DISPATCH WORKFLOW DEMO");
        System.out.println("=".repeat(100));
        System.out.println("This demo showcases the implementation of 4 design patterns:");
        System.out.println("1. Template Method - Fixed workflow steps");
        System.out.println("2. Strategy - Different dispatch behaviors");
        System.out.println("3. Factory - Strategy selection and creation");
        System.out.println("4. Decorator - Cross-cutting concerns (telemetry, retry)");
        System.out.println("=".repeat(100));

        // Demo 1: Urban Critical Outage
        demonstrateUrbanCriticalOutage();
        
        // Demo 2: Rural Storm Outage
        demonstrateRuralStormOutage();
        
        // Demo 3: Standard Outage
        demonstrateStandardOutage();
        
        System.out.println("\n" + "=".repeat(100));
        System.out.println("✅ ALL OUTAGE DISPATCH WORKFLOWS COMPLETED SUCCESSFULLY");
        System.out.println("=".repeat(100));
    }

    private void demonstrateUrbanCriticalOutage() {
        System.out.println("\n" + "🚨".repeat(20));
        System.out.println("DEMO 1: URBAN CRITICAL OUTAGE WORKFLOW");
        System.out.println("🚨".repeat(20));
        
        OutageEvent outageEvent = OutageEvent.builder()
                .eventId("DEMO-URBAN-CRITICAL-001")
                .sourceSystem("SCADA")
                .eventTime(Instant.now())
                .feederType("URBAN")
                .isCritical(true)
                .stormLevel(2)
                .affectedCustomers(500)
                .location("Downtown Business District")
                .description("Power outage affecting critical business customers")
                .build();
        
        executeWorkflow(outageEvent);
    }

    private void demonstrateRuralStormOutage() {
        System.out.println("\n" + "⛈️".repeat(20));
        System.out.println("DEMO 2: RURAL STORM OUTAGE WORKFLOW");
        System.out.println("⛈️".repeat(20));
        
        OutageEvent outageEvent = OutageEvent.builder()
                .eventId("DEMO-RURAL-STORM-002")
                .sourceSystem("SCADA")
                .eventTime(Instant.now())
                .feederType("RURAL")
                .isCritical(false)
                .stormLevel(8)
                .affectedCustomers(150)
                .location("Rural County Area")
                .description("Storm-related power outage in rural area")
                .build();
        
        executeWorkflow(outageEvent);
    }

    private void demonstrateStandardOutage() {
        System.out.println("\n" + "🔧".repeat(20));
        System.out.println("DEMO 3: STANDARD OUTAGE WORKFLOW");
        System.out.println("🔧".repeat(20));
        
        OutageEvent outageEvent = OutageEvent.builder()
                .eventId("DEMO-STANDARD-003")
                .sourceSystem("SCADA")
                .eventTime(Instant.now())
                .feederType("URBAN")
                .isCritical(false)
                .stormLevel(1)
                .affectedCustomers(50)
                .location("Residential Suburb")
                .description("Routine maintenance-related outage")
                .build();
        
        executeWorkflow(outageEvent);
    }

    private void executeWorkflow(OutageEvent outageEvent) {
        try {
            System.out.println("\n📋 OUTAGE EVENT DETAILS:");
            System.out.println("   - Event ID: " + outageEvent.getEventId());
            System.out.println("   - Source: " + outageEvent.getSourceSystem());
            System.out.println("   - Feeder Type: " + outageEvent.getFeederType());
            System.out.println("   - Critical: " + outageEvent.isCritical());
            System.out.println("   - Storm Level: " + outageEvent.getStormLevel());
            System.out.println("   - Affected Customers: " + outageEvent.getAffectedCustomers());
            System.out.println("   - Location: " + outageEvent.getLocation());
            
            // Execute the workflow using Template Method pattern
            OutageWorkFlow workflow = workflowFactory.getWorkflow("SCADA");
            workflow.startOutageWorkflow(outageEvent);
            
            System.out.println("\n📊 FINAL EVENT STATE:");
            System.out.println("   - Priority: " + outageEvent.getPriority() + "/5");
            System.out.println("   - Dispatch Strategy: " + outageEvent.getDispatchStrategy());
            
        } catch (Exception e) {
            System.err.println("❌ WORKFLOW EXECUTION FAILED: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
