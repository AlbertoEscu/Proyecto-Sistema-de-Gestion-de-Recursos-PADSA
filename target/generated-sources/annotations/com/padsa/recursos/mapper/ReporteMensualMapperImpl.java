package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.ReporteMensualRequestDTO;
import com.padsa.recursos.dto.ReporteMensualResponseDTO;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import com.padsa.recursos.model.entity.ReporteMensualEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-20T12:27:45-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.6 (Oracle Corporation)"
)
@Component
public class ReporteMensualMapperImpl implements ReporteMensualMapper {

    @Override
    public ReporteMensualResponseDTO toResponseDTO(ReporteMensualEntity entity) {
        if ( entity == null ) {
            return null;
        }

        ReporteMensualResponseDTO reporteMensualResponseDTO = new ReporteMensualResponseDTO();

        reporteMensualResponseDTO.setEmpleadoId( entityEmpleadoId( entity ) );
        reporteMensualResponseDTO.setEmpleadoClave( entityEmpleadoClave( entity ) );
        reporteMensualResponseDTO.setId( entity.getId() );
        reporteMensualResponseDTO.setClave( entity.getClave() );
        reporteMensualResponseDTO.setFecha( entity.getFecha() );
        reporteMensualResponseDTO.setUsuarioWindows( entity.getUsuarioWindows() );
        reporteMensualResponseDTO.setNombreProfesional( entity.getNombreProfesional() );
        reporteMensualResponseDTO.setProyectoNombre( entity.getProyectoNombre() );
        reporteMensualResponseDTO.setJiraId( entity.getJiraId() );
        reporteMensualResponseDTO.setActividades( entity.getActividades() );
        reporteMensualResponseDTO.setHoras( entity.getHoras() );
        reporteMensualResponseDTO.setEntregables( entity.getEntregables() );
        reporteMensualResponseDTO.setComentarios( entity.getComentarios() );
        reporteMensualResponseDTO.setEstatus( entity.getEstatus() );
        reporteMensualResponseDTO.setCreatedAt( entity.getCreatedAt() );
        reporteMensualResponseDTO.setUpdatedAt( entity.getUpdatedAt() );
        reporteMensualResponseDTO.setCreatedBy( entity.getCreatedBy() );
        reporteMensualResponseDTO.setUpdatedBy( entity.getUpdatedBy() );

        return reporteMensualResponseDTO;
    }

    @Override
    public ReporteMensualEntity toEntity(ReporteMensualRequestDTO requestDTO) {
        if ( requestDTO == null ) {
            return null;
        }

        ReporteMensualEntity reporteMensualEntity = new ReporteMensualEntity();

        reporteMensualEntity.setClave( requestDTO.getClave() );
        reporteMensualEntity.setFecha( requestDTO.getFecha() );
        reporteMensualEntity.setUsuarioWindows( requestDTO.getUsuarioWindows() );
        reporteMensualEntity.setNombreProfesional( requestDTO.getNombreProfesional() );
        reporteMensualEntity.setProyectoNombre( requestDTO.getProyectoNombre() );
        reporteMensualEntity.setJiraId( requestDTO.getJiraId() );
        reporteMensualEntity.setActividades( requestDTO.getActividades() );
        reporteMensualEntity.setHoras( requestDTO.getHoras() );
        reporteMensualEntity.setEntregables( requestDTO.getEntregables() );
        reporteMensualEntity.setComentarios( requestDTO.getComentarios() );

        return reporteMensualEntity;
    }

    @Override
    public void updateEntityFromDTO(ReporteMensualRequestDTO requestDTO, ReporteMensualEntity entity) {
        if ( requestDTO == null ) {
            return;
        }

        entity.setClave( requestDTO.getClave() );
        entity.setFecha( requestDTO.getFecha() );
        entity.setUsuarioWindows( requestDTO.getUsuarioWindows() );
        entity.setNombreProfesional( requestDTO.getNombreProfesional() );
        entity.setProyectoNombre( requestDTO.getProyectoNombre() );
        entity.setJiraId( requestDTO.getJiraId() );
        entity.setActividades( requestDTO.getActividades() );
        entity.setHoras( requestDTO.getHoras() );
        entity.setEntregables( requestDTO.getEntregables() );
        entity.setComentarios( requestDTO.getComentarios() );
    }

    private Long entityEmpleadoId(ReporteMensualEntity reporteMensualEntity) {
        if ( reporteMensualEntity == null ) {
            return null;
        }
        EmpleadoEntity empleado = reporteMensualEntity.getEmpleado();
        if ( empleado == null ) {
            return null;
        }
        Long id = empleado.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityEmpleadoClave(ReporteMensualEntity reporteMensualEntity) {
        if ( reporteMensualEntity == null ) {
            return null;
        }
        EmpleadoEntity empleado = reporteMensualEntity.getEmpleado();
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
