package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.TarifaRequestDTO;
import com.padsa.recursos.dto.TarifaResponseDTO;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import com.padsa.recursos.model.entity.ProyectoEntity;
import com.padsa.recursos.model.entity.TarifaEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-20T12:27:45-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.6 (Oracle Corporation)"
)
@Component
public class TarifaMapperImpl implements TarifaMapper {

    @Override
    public TarifaResponseDTO toResponseDTO(TarifaEntity entity) {
        if ( entity == null ) {
            return null;
        }

        TarifaResponseDTO tarifaResponseDTO = new TarifaResponseDTO();

        tarifaResponseDTO.setProyectoId( entityProyectoId( entity ) );
        tarifaResponseDTO.setProyectoClave( entityProyectoClave( entity ) );
        tarifaResponseDTO.setEmpleadoId( entityEmpleadoId( entity ) );
        tarifaResponseDTO.setEmpleadoClave( entityEmpleadoClave( entity ) );
        tarifaResponseDTO.setId( entity.getId() );
        tarifaResponseDTO.setClave( entity.getClave() );
        tarifaResponseDTO.setTarifaHora( entity.getTarifaHora() );
        tarifaResponseDTO.setTarifaAlianza( entity.getTarifaAlianza() );
        tarifaResponseDTO.setTarifaAxity( entity.getTarifaAxity() );
        tarifaResponseDTO.setNivelDescuento( entity.getNivelDescuento() );
        tarifaResponseDTO.setEstatus( entity.getEstatus() );
        tarifaResponseDTO.setCreatedAt( entity.getCreatedAt() );
        tarifaResponseDTO.setUpdatedAt( entity.getUpdatedAt() );
        tarifaResponseDTO.setCreatedBy( entity.getCreatedBy() );
        tarifaResponseDTO.setUpdatedBy( entity.getUpdatedBy() );

        return tarifaResponseDTO;
    }

    @Override
    public TarifaEntity toEntity(TarifaRequestDTO requestDTO) {
        if ( requestDTO == null ) {
            return null;
        }

        TarifaEntity tarifaEntity = new TarifaEntity();

        tarifaEntity.setClave( requestDTO.getClave() );
        tarifaEntity.setTarifaHora( requestDTO.getTarifaHora() );
        tarifaEntity.setTarifaAlianza( requestDTO.getTarifaAlianza() );
        tarifaEntity.setTarifaAxity( requestDTO.getTarifaAxity() );
        tarifaEntity.setNivelDescuento( requestDTO.getNivelDescuento() );

        return tarifaEntity;
    }

    @Override
    public void updateEntityFromDTO(TarifaRequestDTO requestDTO, TarifaEntity entity) {
        if ( requestDTO == null ) {
            return;
        }

        entity.setClave( requestDTO.getClave() );
        entity.setTarifaHora( requestDTO.getTarifaHora() );
        entity.setTarifaAlianza( requestDTO.getTarifaAlianza() );
        entity.setTarifaAxity( requestDTO.getTarifaAxity() );
        entity.setNivelDescuento( requestDTO.getNivelDescuento() );
    }

    private Long entityProyectoId(TarifaEntity tarifaEntity) {
        if ( tarifaEntity == null ) {
            return null;
        }
        ProyectoEntity proyecto = tarifaEntity.getProyecto();
        if ( proyecto == null ) {
            return null;
        }
        Long id = proyecto.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityProyectoClave(TarifaEntity tarifaEntity) {
        if ( tarifaEntity == null ) {
            return null;
        }
        ProyectoEntity proyecto = tarifaEntity.getProyecto();
        if ( proyecto == null ) {
            return null;
        }
        String clave = proyecto.getClave();
        if ( clave == null ) {
            return null;
        }
        return clave;
    }

    private Long entityEmpleadoId(TarifaEntity tarifaEntity) {
        if ( tarifaEntity == null ) {
            return null;
        }
        EmpleadoEntity empleado = tarifaEntity.getEmpleado();
        if ( empleado == null ) {
            return null;
        }
        Long id = empleado.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityEmpleadoClave(TarifaEntity tarifaEntity) {
        if ( tarifaEntity == null ) {
            return null;
        }
        EmpleadoEntity empleado = tarifaEntity.getEmpleado();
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
