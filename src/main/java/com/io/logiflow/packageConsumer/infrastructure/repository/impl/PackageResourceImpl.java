package com.io.logiflow.packageConsumer.infrastructure.repository.impl;

import com.io.logiflow.packageConsumer.domain.PackageResource;
import com.io.logiflow.packageConsumer.infrastructure.dao.Package;
import com.io.logiflow.packageConsumer.infrastructure.dao.Truck;
import com.io.logiflow.packageConsumer.infrastructure.repository.PackageJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class PackageResourceImpl implements PackageResource {
    private final PackageJpaRepository packageJpaRepository;

    @Override
    public List<Package> findAllByUuidIn(List<UUID> packageId) {
        return packageJpaRepository.findAllByUuidIn(packageId);
    }

    @Override
    public String findByTrackingNumber(String trackingNumber) {
        return packageJpaRepository.findByTrackingNumber(trackingNumber);
    }

    @Override
    public long getNextTrackingSequenceValue() {
        return 0;
    }

    @Override
    public Optional<Package> findPackageByTrackingNumber(String trackingNumber) {
        return packageJpaRepository.findPackageByTrackingNumber(trackingNumber);
    }

    @Override
    public Optional<Package> findPackageByUuid(UUID uuid) {
        return packageJpaRepository.findPackageByUuid(uuid);
    }

    @Override
    public List<Package> findAllByTruck(Truck truck) {
        return packageJpaRepository.findAllByTruck(truck);
    }

    @Override
    public Page<Package> findAll(Specification<Package> spec, Pageable pageable) {
        return packageJpaRepository.findAll(spec, pageable);
    }
}
