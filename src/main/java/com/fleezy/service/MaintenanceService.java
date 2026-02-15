package com.fleezy.service;

import com.fleezy.dto.MaintenanceDto;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MaintenanceService {
    void addMaintenance(MaintenanceDto maintenanceDto);
    Page<MaintenanceDto> showMaintenances(Pageable pageable);
    void deleteMaintenance(Integer id);
    void editMaintenance(@Valid MaintenanceDto maintenanceDto);
}
