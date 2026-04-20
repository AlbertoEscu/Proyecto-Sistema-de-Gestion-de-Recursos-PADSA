package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.CompaniaRequestDTO;
import com.padsa.recursos.dto.CompaniaResponseDTO;
import com.padsa.recursos.model.entity.CompaniaEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-20T12:27:45-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.6 (Oracle Corporation)"
)
@Component
public class CompaniaMapperImpl implements CompaniaMapper {

    @Override
    public CompaniaResponseDTO toResponseDTO(CompaniaEntity entity) {
        if ( entity == null ) {
            return null;
        }

        CompaniaResponseDTO companiaResponseDTO = new CompaniaResponseDTO();

        companiaResponseDTO.setId( entity.getId() );
        companiaResponseDTO.setClave( entity.getClave() );
        companiaResponseDTO.setNombre( entity.getNombre() );
        companiaResponseDTO.setRfc( entity.getRfc() );
        companiaResponseDTO.setDireccionFiscal( entity.getDireccionFiscal() );
        companiaResponseDTO.setEstatus( entity.getEstatus() );
        companiaResponseDTO.setCreatedAt( entity.getCreatedAt() );
        companiaResponseDTO.setUpdatedAt( entity.getUpdatedAt() );
        companiaResponseDTO.setCreatedBy( entity.getCreatedBy() );
        companiaResponseDTO.setUpdatedBy( entity.getUpdatedBy() );

        return companiaResponseDTO;
    }

    @Override
    public CompaniaEntity toEntity(CompaniaRequestDTO requestDTO) {
        if ( requestDTO == null ) {
            return null;
        }

        CompaniaEntity companiaEntity = new CompaniaEntity();

        companiaEntity.setClave( requestDTO.getClave() );
        companiaEntity.setNombre( requestDTO.getNombre() );
        companiaEntity.setRfc( requestDTO.getRfc() );
        companiaEntity.setDireccionFiscal( requestDTO.getDireccionFiscal() );

        return companiaEntity;
    }

    @Override
    public void updateEntityFromDTO(CompaniaRequestDTO requestDTO, CompaniaEntity entity) {
        if ( requestDTO == null ) {
            return;
        }

        entity.setClave( requestDTO.getClave() );
        entity.setNombre( requestDTO.getNombre() );
        entity.setRfc( requestDTO.getRfc() );
        entity.setDireccionFiscal( requestDTO.getDireccionFiscal() );
    }
}
