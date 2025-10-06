package com.streamnz.practised.service.workflow;

import com.streamnz.practised.WorkflowType;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * OutageWorkflowFactory manages the creation and retrieval of workflow instances
 * This factory implements the Factory pattern to encapsulate workflow creation logic
 * and uses Spring's ApplicationContext to discover workflow implementations
 * 
 * @Author cheng hao
 * @Date 06/10/2025 11:50
 */
@Service
public class OutageWorkflowFactory implements ApplicationContextAware {

    private final Map<String, OutageWorkFlow> workflows;

    private ApplicationContext applicationContext;

    public OutageWorkflowFactory() {
        workflows = new ConcurrentHashMap<>();
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
       this.applicationContext = applicationContext;
    }

    @PostConstruct
    public void init() {
        Map<String, Object> beans = applicationContext.getBeansWithAnnotation(WorkflowType.class);
        for (Object bean : beans.values()) {
            if (bean instanceof OutageWorkFlow) {
                WorkflowType annotation = bean.getClass().getAnnotation(WorkflowType.class);
                if (annotation != null) {
                    String type = annotation.value();
                    workflows.put(type, (OutageWorkFlow) bean);
                }
            }
        }
    }

    public OutageWorkFlow getWorkflow(String type) {
        // validation
        if (type == null || type.isEmpty()) {
            throw new IllegalArgumentException("Type cannot be null or empty");
        }
        OutageWorkFlow outageWorkFlow = workflows.get(type);
        if (outageWorkFlow == null) {
            throw new IllegalArgumentException("No workflow found for type: " + type);
        }
        return outageWorkFlow;
    }
}
