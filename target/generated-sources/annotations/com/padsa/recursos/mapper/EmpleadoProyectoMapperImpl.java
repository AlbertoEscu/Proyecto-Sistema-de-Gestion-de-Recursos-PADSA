package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.EmpleadoProyectoRequestDTO;
import com.padsa.recursos.dto.EmpleadoProyectoResponseDTO;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import com.padsa.recursos.model.entity.EmpleadoProyectoEntity;
import com.padsa.recursos.model.entity.ProyectoEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-20T12:27:45-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.6 (Oracle Corporation)"
)
@Component
public class EmpleadoProyectoMapperImpl implements EmpleadoProyectoMapper {

    @Override
    public EmpleadoProyectoResponseDTO toResponseDTO(EmpleadoProyectoEntity entity) {
        if ( entity == null ) {
            return null;
        }

        EmpleadoProyectoResponseDTO empleadoProyectoResponseDTO = new EmpleadoProyectoResponseDTO();

        empleadoProyectoResponseDTO.setEmpleadoId( entityEmpleadoId( entity ) );
        empleadoProyectoResponseDTO.setEmpleadoClave( entityEmpleadoClave( entity ) );
        empleadoProyectoResponseDTO.setProyectoId( entityProyectoId( entity ) );
        empleadoProyectoResponseDTO.setProyectoClave( entityProyectoClave( entity ) );
        empleadoProyectoResponseDTO.setId( entity.getId() );
        empleadoProyectoResponseDTO.setClave( entity.getClave() );
        empleadoProyectoResponseDTO.setEstatus( entity.getEstatus() );
        empleadoProyectoResponseDTO.setCreatedAt( entity.getCreatedAt() );
        empleadoProyectoResponseDTO.setUpdatedAt( entity.getUpdatedAt() );
        empleadoProyectoResponseDTO.setCreatedBy( entity.getCreatedBy() );
        empleadoProyectoResponseDTO.setUpdatedBy( entity.getUpdatedBy() );

        return empleadoProyectoResponseDTO;
    }

    @Override
    public EmpleadoProyectoEntity toEntity(EmpleadoProyectoRequestDTO requestDTO) {
        if ( requestDTO == null ) {
            return null;
        }

        EmpleadoProyectoEntity empleadoProyectoEntity = new EmpleadoProyectoEntity();

        empleadoProyectoEntity.setClave( requestDTO.getClave() );

        return empleadoProyectoEntity;
    }

    @Override
    public void updateEntityFromDTO(EmpleadoProyectoRequestDTO requestDTO, EmpleadoProyectoEntity entity) {
        if ( requestDTO == null ) {
            return;
        }

        entity.setClave( requestDTO.getClave() );
    }

    private Long entityEmpleadoId(EmpleadoProyectoEntity empleadoProyectoEntity) {
        if ( empleadoProyectoEntity == null ) {
            return null;
        }
        EmpleadoEntity empleado = empleadoProyectoEntity.getEmpleado();
        if ( empleado == null ) {
            return null;
        }
        Long id = empleado.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityEmpleadoClave(EmpleadoProyectoEntity empleadoProyectoEntity) {
        if ( empleadoProyectoEntity == null ) {
            return null;
        }
        EmpleadoEntity empleado = empleadoProyectoEntity.getEmpleado();
        if ( empleado == null ) {
            return null;
        }
        String clave = empleado.getClave();
        if ( clave == null ) {
            return null;
        }
        return clave;
    }

    private Long entityProyectoId(EmpleadoProyectoEntity empleadoProyectoEntity) {
        if ( empleadoProyectoEntity == null ) {
            return null;
        }
        ProyectoEntity proyecto = empleadoProyectoEntity.getProyecto();
        if ( proyecto == null ) {
            return null;
        }
        Long id = proyecto.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityProyectoClave(EmpleadoProyectoEntity empleadoProyectoEntity) {
        if ( empleadoProyectoEntity == null ) {
            return null;
        }
        ProyectoEntity proyecto = empleadoProyectoEntity.getProyecto();
        if ( proyecto == null ) {
            return null;
        }
        String clave = proyecto.getClave();
        if ( clave == null ) {
            return null;
        }
        return clave;
    }
}
