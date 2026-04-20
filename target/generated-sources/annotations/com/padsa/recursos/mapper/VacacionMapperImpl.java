package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.VacacionRequestDTO;
import com.padsa.recursos.dto.VacacionResponseDTO;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import com.padsa.recursos.model.entity.VacacionEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-20T12:27:46-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.6 (Oracle Corporation)"
)
@Component
public class VacacionMapperImpl implements VacacionMapper {

    @Override
    public VacacionResponseDTO toResponseDTO(VacacionEntity entity) {
        if ( entity == null ) {
            return null;
        }

        VacacionResponseDTO vacacionResponseDTO = new VacacionResponseDTO();

        vacacionResponseDTO.setEmpleadoId( entityEmpleadoId( entity ) );
        vacacionResponseDTO.setEmpleadoClave( entityEmpleadoClave( entity ) );
        vacacionResponseDTO.setId( entity.getId() );
        vacacionResponseDTO.setClave( entity.getClave() );
        vacacionResponseDTO.setFechaInicio( entity.getFechaInicio() );
        vacacionResponseDTO.setFechaFin( entity.getFechaFin() );
        vacacionResponseDTO.setDias( entity.getDias() );
        vacacionResponseDTO.setDescripcion( entity.getDescripcion() );
        vacacionResponseDTO.setEstatus( entity.getEstatus() );
        vacacionResponseDTO.setCreatedAt( entity.getCreatedAt() );
        vacacionResponseDTO.setUpdatedAt( entity.getUpdatedAt() );
        vacacionResponseDTO.setCreatedBy( entity.getCreatedBy() );
        vacacionResponseDTO.setUpdatedBy( entity.getUpdatedBy() );

        return vacacionResponseDTO;
    }

    @Override
    public VacacionEntity toEntity(VacacionRequestDTO requestDTO) {
        if ( requestDTO == null ) {
            return null;
        }

        VacacionEntity vacacionEntity = new VacacionEntity();

        vacacionEntity.setClave( requestDTO.getClave() );
        vacacionEntity.setFechaInicio( requestDTO.getFechaInicio() );
        vacacionEntity.setFechaFin( requestDTO.getFechaFin() );
        vacacionEntity.setDias( requestDTO.getDias() );
        vacacionEntity.setDescripcion( requestDTO.getDescripcion() );

        return vacacionEntity;
    }

    @Override
    public void updateEntityFromDTO(VacacionRequestDTO requestDTO, VacacionEntity entity) {
        if ( requestDTO == null ) {
            return;
        }

        entity.setClave( requestDTO.getClave() );
        entity.setFechaInicio( requestDTO.getFechaInicio() );
        entity.setFechaFin( requestDTO.getFechaFin() );
        entity.setDias( requestDTO.getDias() );
        entity.setDescripcion( requestDTO.getDescripcion() );
    }

    private Long entityEmpleadoId(VacacionEntity vacacionEntity) {
        if ( vacacionEntity == null ) {
            return null;
        }
        EmpleadoEntity empleado = vacacionEntity.getEmpleado();
        if ( empleado == null ) {
            return null;
        }
        Long id = empleado.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityEmpleadoClave(VacacionEntity vacacionEntity) {
        if ( vacacionEntity == null ) {
            return null;
        }
        EmpleadoEntity empleado = vacacionEntity.getEmpleado();
        if ( empleado == null ) {
            return null;
        }
        String clave = empleado.getClave();
        if ( clave == null ) {
            return null;
        }
        return clave;
    }
}
