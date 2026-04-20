package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.ProveedorRequestDTO;
import com.padsa.recursos.dto.ProveedorResponseDTO;
import com.padsa.recursos.model.entity.CompaniaEntity;
import com.padsa.recursos.model.entity.ProveedorEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-20T12:27:46-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.6 (Oracle Corporation)"
)
@Component
public class ProveedorMapperImpl implements ProveedorMapper {

    @Override
    public ProveedorResponseDTO toResponseDTO(ProveedorEntity entity) {
        if ( entity == null ) {
            return null;
        }

        ProveedorResponseDTO proveedorResponseDTO = new ProveedorResponseDTO();

        proveedorResponseDTO.setCompaniaId( entityCompaniaId( entity ) );
        proveedorResponseDTO.setCompaniaClave( entityCompaniaClave( entity ) );
        proveedorResponseDTO.setId( entity.getId() );
        proveedorResponseDTO.setClave( entity.getClave() );
        proveedorResponseDTO.setNombreCompleto( entity.getNombreCompleto() );
        proveedorResponseDTO.setCurp( entity.getCurp() );
        proveedorResponseDTO.setRfc( entity.getRfc() );
        proveedorResponseDTO.setTelefono( entity.getTelefono() );
        proveedorResponseDTO.setEmail( entity.getEmail() );
        proveedorResponseDTO.setDireccion( entity.getDireccion() );
        proveedorResponseDTO.setTipoRecurso( entity.getTipoRecurso() );
        proveedorResponseDTO.setNss( entity.getNss() );
        proveedorResponseDTO.setEstatus( entity.getEstatus() );
        proveedorResponseDTO.setCreatedAt( entity.getCreatedAt() );
        proveedorResponseDTO.setUpdatedAt( entity.getUpdatedAt() );
        proveedorResponseDTO.setCreatedBy( entity.getCreatedBy() );
        proveedorResponseDTO.setUpdatedBy( entity.getUpdatedBy() );

        return proveedorResponseDTO;
    }

    @Override
    public ProveedorEntity toEntity(ProveedorRequestDTO requestDTO) {
        if ( requestDTO == null ) {
            return null;
        }

        ProveedorEntity proveedorEntity = new ProveedorEntity();

        proveedorEntity.setClave( requestDTO.getClave() );
        proveedorEntity.setNombreCompleto( requestDTO.getNombreCompleto() );
        proveedorEntity.setCurp( requestDTO.getCurp() );
        proveedorEntity.setRfc( requestDTO.getRfc() );
        proveedorEntity.setTelefono( requestDTO.getTelefono() );
        proveedorEntity.setEmail( requestDTO.getEmail() );
        proveedorEntity.setDireccion( requestDTO.getDireccion() );
        proveedorEntity.setTipoRecurso( requestDTO.getTipoRecurso() );
        proveedorEntity.setNss( requestDTO.getNss() );

        return proveedorEntity;
    }

    @Override
    public void updateEntityFromDTO(ProveedorRequestDTO requestDTO, ProveedorEntity entity) {
        if ( requestDTO == null ) {
            return;
        }

        entity.setClave( requestDTO.getClave() );
        entity.setNombreCompleto( requestDTO.getNombreCompleto() );
        entity.setCurp( requestDTO.getCurp() );
        entity.setRfc( requestDTO.getRfc() );
        entity.setTelefono( requestDTO.getTelefono() );
        entity.setEmail( requestDTO.getEmail() );
        entity.setDireccion( requestDTO.getDireccion() );
        entity.setTipoRecurso( requestDTO.getTipoRecurso() );
        entity.setNss( requestDTO.getNss() );
    }

    private Long entityCompaniaId(ProveedorEntity proveedorEntity) {
        if ( proveedorEntity == null ) {
            return null;
        }
        CompaniaEntity compania = proveedorEntity.getCompania();
        if ( compania == null ) {
            return null;
        }
        Long id = compania.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityCompaniaClave(ProveedorEntity proveedorEntity) {
        if ( proveedorEntity == null ) {
            return null;
        }
        CompaniaEntity compania = proveedorEntity.getCompania();
        if ( compania == null ) {
            return null;
        }
        String clave = compania.getClave();
        if ( clave == null ) {
            return null;
        }
        return clave;
    }
}
