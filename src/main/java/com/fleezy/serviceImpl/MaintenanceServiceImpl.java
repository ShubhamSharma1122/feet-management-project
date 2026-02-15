package com.fleezy.serviceImpl;


import com.fleezy.exceptionhandler.MaintenanceNotFoundException;
import com.fleezy.mapper.MaintenanceMapper;
import com.fleezy.service.MaintenanceService;

import jakarta.validation.Valid;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fleezy.dto.MaintenanceDto;
import com.fleezy.entity.Maintenance;
import com.fleezy.entity.Vehicle;
import com.fleezy.reposistory.MaintenanceReposistory;
import com.fleezy.reposistory.VehicleRepository;

@Service
@Slf4j
@Transactional(rollbackFor = Throwable.class)
public class MaintenanceServiceImpl implements MaintenanceService {

	private final MaintenanceReposistory maintenanceReposistory;
	private final VehicleRepository vehicleRepository;
	private final MaintenanceMapper maintenanceMapper;

	public MaintenanceServiceImpl(MaintenanceReposistory maintenanceReposistory, VehicleRepository vehicleRepository,
			MaintenanceMapper maintenanceMapper) {
		this.maintenanceReposistory = maintenanceReposistory;
		this.vehicleRepository = vehicleRepository;
		this.maintenanceMapper = maintenanceMapper;
	}

	/**
	 * add Maintenance
	 */
	@Override
	public void addMaintenance(MaintenanceDto maintenanceDto) {
		log.info("Entering addMaintenance MaintenanceServiceImpl");
		Vehicle vehicle = vehicleRepository.findById(maintenanceDto.getVehicleId())
				.orElseThrow(() -> new RuntimeException("Vehicle not found"));
		Maintenance maintenance = maintenanceMapper.toEntity(maintenanceDto, vehicle);
		maintenanceReposistory.save(maintenance);
		log.info("Exiting addMaintenance MaintenanceServiceImpl");
	}

	/**
	 * show Maintenance
	 */

	@Override
	public Page<MaintenanceDto> showMaintenances(Pageable pageable) {
		log.info("Entering showMaintenances MaintenanceServiceImpl");
		Page<Maintenance> maintenancePage = maintenanceReposistory.findAll(pageable);
		Page<MaintenanceDto> dtoPage = maintenancePage.map(maintenanceMapper::toDto);
		log.info("Exiting showMaintenances MaintenanceServiceImpl");
		return dtoPage;
	}

	/**
	 * delete Maintenance
	 */
	@Override
	public void deleteMaintenance(Integer id) {
		log.info("Entering deleteMaintenance MaintenanceServiceImpl");
		if(!maintenanceReposistory.existsById(id))
		{
			throw new MaintenanceNotFoundException("Maintenance not found");
		}
		maintenanceReposistory.deleteById(id);
		log.info("Exiting deleteMaintenance MaintenanceServiceImpl");
	}

	/**
	 * edit Maintenance
	 * @param maintenanceDto
	 */
	@Override
	public void editMaintenance(@Valid MaintenanceDto maintenanceDto) {
		log.info("Entering editMaintenance MaintenanceServiceImpl");
		/**
		 * checking vehicle is present
		 */
		Vehicle vehicle = vehicleRepository.findById(maintenanceDto.getVehicleId())
				.orElseThrow(() -> new RuntimeException("Vehicle not found"));
		Maintenance maintenance = maintenanceMapper.toEntity(maintenanceDto, vehicle);

		/**
		 * update
		 */
		maintenanceReposistory.updateMaintenance(maintenance.getMaintenanceId(), maintenance.getServiceDate(),
				maintenance.getDescription(), maintenance.getCost(), maintenance.getServiceProvider());
		log.info("Exiting editMaintenance MaintenanceServiceImpl");
	}

}
