package com.io.logiflow.packageConsumer.application.service;

import com.io.logiflow.packageConsumer.domain.TruckRepository;
import com.io.logiflow.packageConsumer.domain.model.TruckModel;
import com.io.logiflow.packageConsumer.domain.specification.TruckSpecifications;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static com.io.logiflow.packageConsumer.domain.validator.DimensionValidator.validateDimensions;
import static com.io.logiflow.packageConsumer.domain.validator.DimensionValidator.validateNotBlank;

@Service
@RequiredArgsConstructor
public class TruckService {

    private final TruckRepository truckRepository;
    private final CargoSpaceService cargoSpaceService;
    private final TruckMapper truckMapper;
    private final TruckPackingExecutor truckPackingExecutor;
    private static final int MAX_RETRIES = 3;

    @Transactional
    public Page<TruckDTO> getTrucks(TruckFilterDto filter, int page, int size) {
        Pageable pageable = PageRequest.of(page - 1, size);
        Specification<Truck> truckSpecification = TruckSpecifications.buildSpecification(filter);
        Page<Truck> savedTruck = truckRepository.findAll(truckSpecification, pageable);
        return savedTruck.map(truckMapper::toDTO);
    }

    @Transactional
    public PackingResultDTO addPackagesToTruck(PackingRequestDTO packages) {
        int attempt = 0;
        while (true) {
            try {
                return truckPackingExecutor.tryAddPackages(packages);
            } catch (ObjectOptimisticLockingFailureException e) {
                attempt++;
                if (attempt >= MAX_RETRIES) {
                    throw new TruckPackingConflictException(packages.truckId().toString(), e);
                }
            }
        }
    }


    @Transactional
    public TruckResponseDTO createTruck(CreateTruckDTO newTruck) {
        validateNewTruck(newTruck);
        validateDimensions(newTruck.exteriorDimensions(), "Exterior");
        validateDimensions(newTruck.cargoSpaceDimensions(), "Cargo space");
        validateNotBlank(newTruck.licensePlate(), "license_plate");
        if (truckRepository.existsByLicensePlate(newTruck.licensePlate())) {
            throw new ResourceAlreadyExistsException("The truck with license plate " + newTruck.licensePlate() + " already exists");
        }

        TruckModel domainTruck = truckMapper.toTruckModel(newTruck);
        TruckModel savedEntity = truckRepository.save(domainTruck);
        cargoSpaceService.addNewCargoSpaceToTruck(savedEntity, newTruck.cargoSpaceDimensions());

        return truckMapper.toTruckResponseDTO(savedEntity);
    }

    private void validateNewTruck(CreateTruckDTO truck) {
        if (truck == null || truck.exteriorDimensions() == null || truck.maxPayload() == null) {
            throw new IllegalArgumentException("Dimensions and weight are required");
        }
    }
}