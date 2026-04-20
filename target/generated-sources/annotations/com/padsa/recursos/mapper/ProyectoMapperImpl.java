package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.ProyectoRequestDTO;
import com.padsa.recursos.dto.ProyectoResponseDTO;
import com.padsa.recursos.model.entity.ClienteEntity;
import com.padsa.recursos.model.entity.ProyectoEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-20T12:27:46-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.6 (Oracle Corporation)"
)
@Component
public class ProyectoMapperImpl implements ProyectoMapper {

    @Override
    public ProyectoResponseDTO toResponseDTO(ProyectoEntity entity) {
        if ( entity == null ) {
            return null;
        }

        ProyectoResponseDTO proyectoResponseDTO = new ProyectoResponseDTO();

        proyectoResponseDTO.setClienteId( entityClienteId( entity ) );
        proyectoResponseDTO.setClienteClave( entityClienteClave( entity ) );
        proyectoResponseDTO.setId( entity.getId() );
        proyectoResponseDTO.setClave( entity.getClave() );
        proyectoResponseDTO.setNombre( entity.getNombre() );
        proyectoResponseDTO.setFechaInicio( entity.getFechaInicio() );
        proyectoResponseDTO.setFechaFin( entity.getFechaFin() );
        proyectoResponseDTO.setJiraId( entity.getJiraId() );
        proyectoResponseDTO.setModalidad( entity.getModalidad() );
        proyectoResponseDTO.setDirector( entity.getDirector() );
        proyectoResponseDTO.setGerente( entity.getGerente() );
        proyectoResponseDTO.setAreaNegocio( entity.getAreaNegocio() );
        proyectoResponseDTO.setHorasEstimadas( entity.getHorasEstimadas() );
        proyectoResponseDTO.setEstatus( entity.getEstatus() );
        proyectoResponseDTO.setCreatedAt( entity.getCreatedAt() );
        proyectoResponseDTO.setUpdatedAt( entity.getUpdatedAt() );
        proyectoResponseDTO.setCreatedBy( entity.getCreatedBy() );
        proyectoResponseDTO.setUpdatedBy( entity.getUpdatedBy() );

        return proyectoResponseDTO;
    }

    @Override
    public ProyectoEntity toEntity(ProyectoRequestDTO requestDTO) {
        if ( requestDTO == null ) {
            return null;
        }

        ProyectoEntity proyectoEntity = new ProyectoEntity();

        proyectoEntity.setClave( requestDTO.getClave() );
        proyectoEntity.setNombre( requestDTO.getNombre() );
        proyectoEntity.setFechaInicio( requestDTO.getFechaInicio() );
        proyectoEntity.setFechaFin( requestDTO.getFechaFin() );
        proyectoEntity.setJiraId( requestDTO.getJiraId() );
        proyectoEntity.setModalidad( requestDTO.getModalidad() );
        proyectoEntity.setDirector( requestDTO.getDirector() );
        proyectoEntity.setGerente( requestDTO.getGerente() );
        proyectoEntity.setAreaNegocio( requestDTO.getAreaNegocio() );
        proyectoEntity.setHorasEstimadas( requestDTO.getHorasEstimadas() );

        return proyectoEntity;
    }

    @Override
    public void updateEntityFromDTO(ProyectoRequestDTO requestDTO, ProyectoEntity entity) {
        if ( requestDTO == null ) {
            return;
        }

        entity.setClave( requestDTO.getClave() );
        entity.setNombre( requestDTO.getNombre() );
        entity.setFechaInicio( requestDTO.getFechaInicio() );
        entity.setFechaFin( requestDTO.getFechaFin() );
        entity.setJiraId( requestDTO.getJiraId() );
        entity.setModalidad( requestDTO.getModalidad() );
        entity.setDirector( requestDTO.getDirector() );
        entity.setGerente( requestDTO.getGerente() );
        entity.setAreaNegocio( requestDTO.getAreaNegocio() );
        entity.setHorasEstimadas( requestDTO.getHorasEstimadas() );
    }

    private Long entityClienteId(ProyectoEntity proyectoEntity) {
        if ( proyectoEntity == null ) {
            return null;
        }
        ClienteEntity cliente = proyectoEntity.getCliente();
        if ( cliente == null ) {
            return null;
        }
        Long id = cliente.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityClienteClave(ProyectoEntity proyectoEntity) {
        if ( proyectoEntity == null ) {
            return null;
        }
        ClienteEntity cliente = proyectoEntity.getCliente();
        if ( cliente == null ) {
            return null;
        }
        String clave = cliente.getClave();
        if ( clave == null ) {
            return null;
        }
        return clave;
    }
}
