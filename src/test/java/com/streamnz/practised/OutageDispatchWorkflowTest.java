package com.streamnz.practised;

import com.streamnz.practised.model.dto.OutageEvent;
import com.streamnz.practised.service.workflow.OutageWorkflowFactory;
import com.streamnz.practised.service.workflow.OutageWorkFlow;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Instant;

/**
 * OutageDispatchWorkflowTest demonstrates the complete outage dispatch workflow
 * This test showcases all four design patterns working together:
 * - Template Method: Fixed workflow steps
 * - Strategy: Different dispatch behaviors
 * - Factory: Strategy selection and creation
 * - Decorator: Cross-cutting concerns (telemetry, retry)
 * 
 * @Author cheng hao
 * @Date 06/10/2025 12:40
 */
@SpringBootTest
public class OutageDispatchWorkflowTest {

    @Autowired
    private OutageWorkflowFactory workflowFactory;

    @Test
    public void testUrbanCriticalOutage() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("🚨 TESTING URBAN CRITICAL OUTAGE WORKFLOW");
        System.out.println("=".repeat(80));
        
        // Create an urban critical outage event
        OutageEvent outageEvent = OutageEvent.builder()
                .eventId("URBAN-CRITICAL-001")
                .sourceSystem("SCADA")
                .eventTime(Instant.now())
                .feederType("URBAN")
                .isCritical(true)
                .stormLevel(2)
                .affectedCustomers(500)
                .location("Downtown Business District")
                .description("Power outage affecting critical business customers")
                .build();
        
        // Execute the workflow
        OutageWorkFlow workflow = workflowFactory.getWorkflow("SCADA");
        workflow.startOutageWorkflow(outageEvent);
        
        System.out.println("\n✅ URBAN CRITICAL OUTAGE WORKFLOW COMPLETED");
        System.out.println("Final Event State: " + outageEvent);
    }

    @Test
    public void testRuralStormOutage() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("⛈️ TESTING RURAL STORM OUTAGE WORKFLOW");
        System.out.println("=".repeat(80));
        
        // Create a rural storm outage event
        OutageEvent outageEvent = OutageEvent.builder()
                .eventId("RURAL-STORM-002")
                .sourceSystem("SCADA")
                .eventTime(Instant.now())
                .feederType("RURAL")
                .isCritical(false)
                .stormLevel(8)
                .affectedCustomers(150)
                .location("Rural County Area")
                .description("Storm-related power outage in rural area")
                .build();
        
        // Execute the workflow
        OutageWorkFlow workflow = workflowFactory.getWorkflow("SCADA");
        workflow.startOutageWorkflow(outageEvent);
        
        System.out.println("\n✅ RURAL STORM OUTAGE WORKFLOW COMPLETED");
        System.out.println("Final Event State: " + outageEvent);
    }

    @Test
    public void testStandardOutage() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("🔧 TESTING STANDARD OUTAGE WORKFLOW");
        System.out.println("=".repeat(80));
        
        // Create a standard outage event
        OutageEvent outageEvent = OutageEvent.builder()
                .eventId("STANDARD-003")
                .sourceSystem("SCADA")
                .eventTime(Instant.now())
                .feederType("URBAN")
                .isCritical(false)
                .stormLevel(1)
                .affectedCustomers(50)
                .location("Residential Suburb")
                .description("Routine maintenance-related outage")
                .build();
        
        // Execute the workflow
        OutageWorkFlow workflow = workflowFactory.getWorkflow("SCADA");
        workflow.startOutageWorkflow(outageEvent);
        
        System.out.println("\n✅ STANDARD OUTAGE WORKFLOW COMPLETED");
        System.out.println("Final Event State: " + outageEvent);
    }

    @Test
    public void testMultipleOutages() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("🔄 TESTING MULTIPLE OUTAGES WORKFLOW");
        System.out.println("=".repeat(80));
        
        // Create multiple outage events
        OutageEvent[] outages = {
            // High priority urban critical
            OutageEvent.builder()
                .eventId("MULTI-URBAN-CRITICAL-001")
                .sourceSystem("SCADA")
                .eventTime(Instant.now())
                .feederType("URBAN")
                .isCritical(true)
                .stormLevel(3)
                .affectedCustomers(800)
                .location("City Center")
                .description("Critical infrastructure outage")
                .build(),
            
            // Medium priority rural storm
            OutageEvent.builder()
                .eventId("MULTI-RURAL-STORM-002")
                .sourceSystem("SCADA")
                .eventTime(Instant.now())
                .feederType("RURAL")
                .isCritical(false)
                .stormLevel(6)
                .affectedCustomers(200)
                .location("Rural Township")
                .description("Storm damage to rural lines")
                .build(),
            
            // Low priority standard
            OutageEvent.builder()
                .eventId("MULTI-STANDARD-003")
                .sourceSystem("SCADA")
                .eventTime(Instant.now())
                .feederType("URBAN")
                .isCritical(false)
                .stormLevel(0)
                .affectedCustomers(25)
                .location("Residential Area")
                .description("Scheduled maintenance")
                .build()
        };
        
        // Execute workflows for all outages
        OutageWorkFlow workflow = workflowFactory.getWorkflow("SCADA");
        
        for (OutageEvent outage : outages) {
            System.out.println("\n" + "-".repeat(60));
            System.out.println("Processing: " + outage.getEventId());
            System.out.println("-".repeat(60));
            
            workflow.startOutageWorkflow(outage);
        }
        
        System.out.println("\n✅ ALL MULTIPLE OUTAGES WORKFLOWS COMPLETED");
        
        // Summary
        System.out.println("\n📊 WORKFLOW SUMMARY:");
        for (OutageEvent outage : outages) {
            System.out.println("   - " + outage.getEventId() + 
                             " | Priority: " + outage.getPriority() + 
                             " | Strategy: " + outage.getDispatchStrategy());
        }
    }
}
