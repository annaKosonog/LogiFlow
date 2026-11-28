package com.io.logiflow.packageConsumer.infrastructure.mapper.web;


import com.io.logiflow.packageConsumer.domain.model.TruckModel;
import com.io.logiflow.packageConsumer.infrastructure.dto.request.CreateTruckDTO;
import com.io.logiflow.packageConsumer.infrastructure.dto.response.TruckDTO;
import com.io.logiflow.packageConsumer.infrastructure.dto.response.TruckResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {PackageMapper.class, CargoSpaceMapper.class, CommonMapper.class})
public interface TruckMapper {


    @Mapping(source = "uuid", target = "idTruck")
    @Mapping(source = "truck", target = "dimensionsDTO")
    TruckDTO toDTO(TruckModel truck);

    @Mapping(source = "idTruck", target = "uuid")
    TruckModel toEntity(TruckDTO truckDTO);


    @Mapping(source = "licensePlate", target = "licensePlate")
    @Mapping(source = "exteriorDimensions.width", target = "width")
    @Mapping(source = "exteriorDimensions.height", target = "height")
    @Mapping(source = "exteriorDimensions.depth_length", target = "length")
    TruckModel toTruckModel(CreateTruckDTO createTruckDTO);


    @Mapping(target = "uuid", source = "uuid")
    @Mapping(source = "licensePlate", target = "licensePlate")
    @Mapping(source = "truck", target = "dimensions")
    TruckResponseDTO toTruckResponseDTO(TruckModel truck);

}
