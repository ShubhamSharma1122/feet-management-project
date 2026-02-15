package com.fleezy.service;

import com.fleezy.dto.IncidentDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IncidentService {
     void addIncident(IncidentDto incidentDto);
     Page<IncidentDto> showIncidents(Pageable pageable);
     void deleteIncident(Integer id);
     void editIncident(IncidentDto dto);
}
