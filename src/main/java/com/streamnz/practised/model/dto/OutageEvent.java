package com.streamnz.practised.model.dto;

import lombok.*;

import java.time.Instant;

/**
 * OutageEvent represents an outage event from upstream systems (SCADA, OMS, AMR)
 * This is the input data model for the outage dispatch workflow
 * 
 * @Author cheng hao
 * @Date 06/10/2025 11:02
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class OutageEvent {

    private String eventId;
    
    // Source system: SCADA, OMS, AMR
    private String sourceSystem;
    
    // Event timestamp
    private Instant eventTime;
    
    // Storm severity level (0-10, where 10 is most severe)
    private int stormLevel;
    
    // Whether this outage affects critical customers
    private boolean isCritical;
    
    // Feeder type: URBAN or RURAL
    private String feederType;
    
    // Number of affected customers
    private int affectedCustomers;
    
    // Priority level computed during workflow (1-5, where 5 is highest priority)
    private int priority;
    
    // Dispatch strategy used for this outage
    private String dispatchStrategy;
    
    // Additional metadata
    private String location;
    private String description;
}
