package com.streamnz.practised.service.outage;

import com.streamnz.practised.model.dto.OutageEvent;

/**
 * OutageService defines the contract for outage-related operations
 * This service handles the core business logic for outage management
 * 
 * @Author cheng hao
 * @Date 06/10/2025 11:31
 */
public interface OutageService {
    /**
     * Save outage event to database or any persistent storage
     * @param outageEvent the outage event to save
     */
    void saveOutageEvent(OutageEvent outageEvent);
}
