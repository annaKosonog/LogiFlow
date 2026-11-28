package com.io.logiflow.packageConsumer.domain.mapper;

import com.io.logiflow.packageConsumer.infrastructure.dao.CargoSpace;
import com.io.logiflow.packageConsumer.infrastructure.dto.response.CargoSpaceDTO;
import com.io.logiflow.packageConsumer.infrastructure.mapper.web.CargoSpaceMapper;
import com.io.logiflow.packageConsumer.infrastructure.mapper.CargoSpaceMapperImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static com.io.logiflow.packageConsumer.domain.dao.CargoSpaceFixture.smallSpace;
import static com.io.logiflow.packageConsumer.domain.dto.response.CargoSpaceDTOFixture.boxFits;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class CargoSpaceMapperTest {

    private CargoSpaceMapper cargoSpaceMapper;

    @BeforeEach
    void setUp() {
        cargoSpaceMapper = new CargoSpaceMapperImpl();
    }

    @Test
    void toDTO_shouldMapAllFieldsCorrectly() {
        CargoSpace cargoSpace = smallSpace();

        CargoSpaceDTO dto = cargoSpaceMapper.toDTO(cargoSpace);

        assertNotNull(dto);
        assertEquals(0, dto.getCoordinatesDTO().x());
        assertEquals(0, dto.getCoordinatesDTO().y());
        assertEquals(0, dto.getCoordinatesDTO().z());
        assertEquals(2, dto.getDimensionsDTO().getHeight());
        assertEquals(2, dto.getDimensionsDTO().getDepth_length());
    }

    @Test
    void toDTO_shouldReturnNull_whenSpaceIsNull() {
        assertNull(cargoSpaceMapper.toDTO(null));
    }

    @Test
    void toEntity_shouldMapAllFieldsCorrectly() {
        CargoSpaceDTO dto = boxFits();

        CargoSpace entity = cargoSpaceMapper.toEntity(dto);

        assertNotNull(entity);
        assertEquals(UUID.fromString("a5c8f3e1-9d2b-4f6a-8c1e-3b7d5e9a2f4c").toString(), entity.getUuid().toString());
    }

    @Test
    void toEntity_shouldReturnNull_whenDtoIsNull() {
        assertNull(cargoSpaceMapper.toEntity(null));
    }


}
