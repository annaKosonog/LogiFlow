package com.io.logiflow.packageConsumer.domain;

import com.io.logiflow.packageConsumer.infrastructure.dao.Package;
import com.io.logiflow.packageConsumer.infrastructure.dao.Truck;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PackageResource {

    // todo change Package JPA to clean java model
    List<Package> findAllByUuidIn(List<UUID> packageId);

    String findByTrackingNumber(String trackingNumber);

    long getNextTrackingSequenceValue();


    Optional<Package> findPackageByTrackingNumber(String trackingNumber);

    Optional<Package> findPackageByUuid(UUID uuid);

    List<Package> findAllByTruck(Truck truck);

    Page<Package> findAll(Specification<Package> spec, Pageable pageable);
}
