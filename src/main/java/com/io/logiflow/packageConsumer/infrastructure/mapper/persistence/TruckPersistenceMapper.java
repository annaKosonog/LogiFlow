package com.io.logiflow.packageConsumer.infrastructure.mapper.persistence;

import com.io.logiflow.packageConsumer.domain.model.TruckModel;
import com.io.logiflow.packageConsumer.infrastructure.dao.Truck;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {CargoSpacePersistenceMapper.class, PackagePersistenceMapper.class})
public interface TruckPersistenceMapper {
    TruckModel toTruckModel(Truck entity);

    Truck toEntity(TruckModel model);
}
