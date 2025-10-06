package com.streamnz.practised.service.workflow.template;

import com.streamnz.practised.model.dto.OutageEvent;
import com.streamnz.practised.service.outage.OutageService;
import com.streamnz.practised.service.workflow.OutageWorkFlow;
import lombok.RequiredArgsConstructor;

/**
 * OutageWorkflowTemplate defines the template method for outage processing workflow
 * This abstract class implements the Template Method pattern, providing a fixed
 * sequence of steps that all outage workflows must follow
 * 
 * Template Method Pattern: Defines the skeleton of the algorithm while allowing
 * subclasses to override specific steps
 * 
 * @Author cheng hao
 * @Date 06/10/2025 11:22
 */
@RequiredArgsConstructor
public abstract class OutageWorkflowTemplate implements OutageWorkFlow {

    private final OutageService outageService;

    /**
     * Template method that defines the fixed sequence of outage processing steps
     * This method cannot be overridden by subclasses (final keyword)
     * 
     * @param outageEvent the outage event to process
     */
    public final void startOutageWorkflow(OutageEvent outageEvent) {
        checkOutageEvent(outageEvent);      // Step 1: Validate input
        computePriority(outageEvent);       // Step 2: Compute priority
        pickStrategy(outageEvent);          // Step 3: Select and execute strategy
        notifyStakeholders(outageEvent);    // Step 4: Notify stakeholders
        saveData(outageEvent);              // Step 5: Save data
    }

    // Hook methods - must be implemented by concrete subclasses
    protected abstract void notifyStakeholders(OutageEvent outageEvent);
    protected abstract void pickStrategy(OutageEvent outageEvent);
    protected abstract void computePriority(OutageEvent outageEvent);
    protected abstract void checkOutageEvent(OutageEvent outageEvent);

    /**
     * Concrete method for saving outage data
     * This method is shared by all workflow implementations
     * 
     * @param outageEvent the outage event to save
     */
    public void saveData(OutageEvent outageEvent) {
        outageService.saveOutageEvent(outageEvent);
    }
}
