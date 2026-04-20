package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.PerfilRequestDTO;
import com.padsa.recursos.dto.PerfilResponseDTO;
import com.padsa.recursos.model.entity.PerfilEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-20T12:27:45-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.6 (Oracle Corporation)"
)
@Component
public class PerfilMapperImpl implements PerfilMapper {

    @Override
    public PerfilResponseDTO toResponseDTO(PerfilEntity entity) {
        if ( entity == null ) {
            return null;
        }

        PerfilResponseDTO perfilResponseDTO = new PerfilResponseDTO();

        perfilResponseDTO.setId( entity.getId() );
        perfilResponseDTO.setClave( entity.getClave() );
        perfilResponseDTO.setNombre( entity.getNombre() );
        perfilResponseDTO.setDescripcion( entity.getDescripcion() );
        perfilResponseDTO.setEstatus( entity.getEstatus() );
        perfilResponseDTO.setCreatedAt( entity.getCreatedAt() );
        perfilResponseDTO.setUpdatedAt( entity.getUpdatedAt() );
        perfilResponseDTO.setCreatedBy( entity.getCreatedBy() );
        perfilResponseDTO.setUpdatedBy( entity.getUpdatedBy() );

        return perfilResponseDTO;
    }

    @Override
    public PerfilEntity toEntity(PerfilRequestDTO requestDTO) {
        if ( requestDTO == null ) {
            return null;
        }

        PerfilEntity perfilEntity = new PerfilEntity();

        perfilEntity.setClave( requestDTO.getClave() );
        perfilEntity.setNombre( requestDTO.getNombre() );
        perfilEntity.setDescripcion( requestDTO.getDescripcion() );

        return perfilEntity;
    }

    @Override
    public void updateEntityFromDTO(PerfilRequestDTO requestDTO, PerfilEntity entity) {
        if ( requestDTO == null ) {
            return;
        }

        entity.setClave( requestDTO.getClave() );
        entity.setNombre( requestDTO.getNombre() );
        entity.setDescripcion( requestDTO.getDescripcion() );
    }
}
