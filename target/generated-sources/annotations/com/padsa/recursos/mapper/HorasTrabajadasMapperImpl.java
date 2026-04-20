package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.HorasTrabajadasRequestDTO;
import com.padsa.recursos.dto.HorasTrabajadasResponseDTO;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import com.padsa.recursos.model.entity.HorasTrabajadasEntity;
import com.padsa.recursos.model.entity.ProyectoEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-20T12:27:46-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.6 (Oracle Corporation)"
)
@Component
public class HorasTrabajadasMapperImpl implements HorasTrabajadasMapper {

    @Override
    public HorasTrabajadasResponseDTO toResponseDTO(HorasTrabajadasEntity entity) {
        if ( entity == null ) {
            return null;
        }

        HorasTrabajadasResponseDTO horasTrabajadasResponseDTO = new HorasTrabajadasResponseDTO();

        horasTrabajadasResponseDTO.setEmpleadoId( entityEmpleadoId( entity ) );
        horasTrabajadasResponseDTO.setEmpleadoClave( entityEmpleadoClave( entity ) );
        horasTrabajadasResponseDTO.setProyectoId( entityProyectoId( entity ) );
        horasTrabajadasResponseDTO.setProyectoClave( entityProyectoClave( entity ) );
        horasTrabajadasResponseDTO.setId( entity.getId() );
        horasTrabajadasResponseDTO.setClave( entity.getClave() );
        horasTrabajadasResponseDTO.setFecha( entity.getFecha() );
        horasTrabajadasResponseDTO.setMes( entity.getMes() );
        horasTrabajadasResponseDTO.setAnio( entity.getAnio() );
        horasTrabajadasResponseDTO.setHoras( entity.getHoras() );
        horasTrabajadasResponseDTO.setDescripcion( entity.getDescripcion() );
        horasTrabajadasResponseDTO.setEstatus( entity.getEstatus() );
        horasTrabajadasResponseDTO.setCreatedAt( entity.getCreatedAt() );
        horasTrabajadasResponseDTO.setUpdatedAt( entity.getUpdatedAt() );
        horasTrabajadasResponseDTO.setCreatedBy( entity.getCreatedBy() );
        horasTrabajadasResponseDTO.setUpdatedBy( entity.getUpdatedBy() );

        return horasTrabajadasResponseDTO;
    }

    @Override
    public HorasTrabajadasEntity toEntity(HorasTrabajadasRequestDTO requestDTO) {
        if ( requestDTO == null ) {
            return null;
        }

        HorasTrabajadasEntity horasTrabajadasEntity = new HorasTrabajadasEntity();

        horasTrabajadasEntity.setClave( requestDTO.getClave() );
        horasTrabajadasEntity.setFecha( requestDTO.getFecha() );
        horasTrabajadasEntity.setMes( requestDTO.getMes() );
        horasTrabajadasEntity.setAnio( requestDTO.getAnio() );
        horasTrabajadasEntity.setHoras( requestDTO.getHoras() );
        horasTrabajadasEntity.setDescripcion( requestDTO.getDescripcion() );

        return horasTrabajadasEntity;
    }

    @Override
    public void updateEntityFromDTO(HorasTrabajadasRequestDTO requestDTO, HorasTrabajadasEntity entity) {
        if ( requestDTO == null ) {
            return;
        }

        entity.setClave( requestDTO.getClave() );
        entity.setFecha( requestDTO.getFecha() );
        entity.setMes( requestDTO.getMes() );
        entity.setAnio( requestDTO.getAnio() );
        entity.setHoras( requestDTO.getHoras() );
        entity.setDescripcion( requestDTO.getDescripcion() );
    }

    private Long entityEmpleadoId(HorasTrabajadasEntity horasTrabajadasEntity) {
        if ( horasTrabajadasEntity == null ) {
            return null;
        }
        EmpleadoEntity empleado = horasTrabajadasEntity.getEmpleado();
        if ( empleado == null ) {
            return null;
        }
        Long id = empleado.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityEmpleadoClave(HorasTrabajadasEntity horasTrabajadasEntity) {
        if ( horasTrabajadasEntity == null ) {
            return null;
        }
        EmpleadoEntity empleado = horasTrabajadasEntity.getEmpleado();
        if ( empleado == null ) {
            return null;
        }
        String clave = empleado.getClave();
        if ( clave == null ) {
            return null;
        }
        return clave;
    }

    private Long entityProyectoId(HorasTrabajadasEntity horasTrabajadasEntity) {
        if ( horasTrabajadasEntity == null ) {
            return null;
        }
        ProyectoEntity proyecto = horasTrabajadasEntity.getProyecto();
        if ( proyecto == null ) {
            return null;
        }
        Long id = proyecto.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityProyectoClave(HorasTrabajadasEntity horasTrabajadasEntity) {
        if ( horasTrabajadasEntity == null ) {
            return null;
        }
        ProyectoEntity proyecto = horasTrabajadasEntity.getProyecto();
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
