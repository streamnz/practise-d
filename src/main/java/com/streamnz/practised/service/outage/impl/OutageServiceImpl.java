package com.streamnz.practised.service.outage.impl;

import com.streamnz.practised.model.dto.OutageEvent;
import com.streamnz.practised.service.outage.OutageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * OutageServiceImpl provides the implementation for outage-related operations
 * This service handles the persistence and business logic for outage events
 * 
 * @Author cheng hao
 * @Date 06/10/2025 11:31
 */
@Service
@RequiredArgsConstructor
public class OutageServiceImpl implements OutageService {

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void saveOutageEvent(OutageEvent outageEvent) {
        // TODO: dao save outageEvent
        System.out.println("Outage event saved: " + outageEvent);
    }
}
