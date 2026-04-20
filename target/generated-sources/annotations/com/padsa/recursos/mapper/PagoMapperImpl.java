package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.PagoRequestDTO;
import com.padsa.recursos.dto.PagoResponseDTO;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import com.padsa.recursos.model.entity.PagoEntity;
import com.padsa.recursos.model.entity.ProyectoEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-20T12:27:45-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.6 (Oracle Corporation)"
)
@Component
public class PagoMapperImpl implements PagoMapper {

    @Override
    public PagoResponseDTO toResponseDTO(PagoEntity entity) {
        if ( entity == null ) {
            return null;
        }

        PagoResponseDTO pagoResponseDTO = new PagoResponseDTO();

        pagoResponseDTO.setEmpleadoId( entityEmpleadoId( entity ) );
        pagoResponseDTO.setEmpleadoClave( entityEmpleadoClave( entity ) );
        pagoResponseDTO.setProyectoId( entityProyectoId( entity ) );
        pagoResponseDTO.setProyectoClave( entityProyectoClave( entity ) );
        pagoResponseDTO.setId( entity.getId() );
        pagoResponseDTO.setClave( entity.getClave() );
        pagoResponseDTO.setMes( entity.getMes() );
        pagoResponseDTO.setAnio( entity.getAnio() );
        pagoResponseDTO.setTotalHoras( entity.getTotalHoras() );
        pagoResponseDTO.setTarifaHora( entity.getTarifaHora() );
        pagoResponseDTO.setMontoTotal( entity.getMontoTotal() );
        pagoResponseDTO.setEstatus( entity.getEstatus() );
        pagoResponseDTO.setCreatedAt( entity.getCreatedAt() );
        pagoResponseDTO.setUpdatedAt( entity.getUpdatedAt() );
        pagoResponseDTO.setCreatedBy( entity.getCreatedBy() );
        pagoResponseDTO.setUpdatedBy( entity.getUpdatedBy() );

        return pagoResponseDTO;
    }

    @Override
    public PagoEntity toEntity(PagoRequestDTO requestDTO) {
        if ( requestDTO == null ) {
            return null;
        }

        PagoEntity pagoEntity = new PagoEntity();

        pagoEntity.setClave( requestDTO.getClave() );
        pagoEntity.setMes( requestDTO.getMes() );
        pagoEntity.setAnio( requestDTO.getAnio() );
        pagoEntity.setTotalHoras( requestDTO.getTotalHoras() );
        pagoEntity.setTarifaHora( requestDTO.getTarifaHora() );
        pagoEntity.setMontoTotal( requestDTO.getMontoTotal() );

        return pagoEntity;
    }

    @Override
    public void updateEntityFromDTO(PagoRequestDTO requestDTO, PagoEntity entity) {
        if ( requestDTO == null ) {
            return;
        }

        entity.setClave( requestDTO.getClave() );
        entity.setMes( requestDTO.getMes() );
        entity.setAnio( requestDTO.getAnio() );
        entity.setTotalHoras( requestDTO.getTotalHoras() );
        entity.setTarifaHora( requestDTO.getTarifaHora() );
        entity.setMontoTotal( requestDTO.getMontoTotal() );
    }

    private Long entityEmpleadoId(PagoEntity pagoEntity) {
        if ( pagoEntity == null ) {
            return null;
        }
        EmpleadoEntity empleado = pagoEntity.getEmpleado();
        if ( empleado == null ) {
            return null;
        }
        Long id = empleado.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityEmpleadoClave(PagoEntity pagoEntity) {
        if ( pagoEntity == null ) {
            return null;
        }
        EmpleadoEntity empleado = pagoEntity.getEmpleado();
        if ( empleado == null ) {
            return null;
        }
        String clave = empleado.getClave();
        if ( clave == null ) {
            return null;
        }
        return clave;
    }

    private Long entityProyectoId(PagoEntity pagoEntity) {
        if ( pagoEntity == null ) {
            return null;
        }
        ProyectoEntity proyecto = pagoEntity.getProyecto();
        if ( proyecto == null ) {
            return null;
        }
        Long id = proyecto.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityProyectoClave(PagoEntity pagoEntity) {
        if ( pagoEntity == null ) {
            return null;
        }
        ProyectoEntity proyecto = pagoEntity.getProyecto();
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
