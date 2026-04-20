package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.ClienteRequestDTO;
import com.padsa.recursos.dto.ClienteResponseDTO;
import com.padsa.recursos.model.entity.ClienteEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-20T12:27:46-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.6 (Oracle Corporation)"
)
@Component
public class ClienteMapperImpl implements ClienteMapper {

    @Override
    public ClienteResponseDTO toResponseDTO(ClienteEntity entity) {
        if ( entity == null ) {
            return null;
        }

        ClienteResponseDTO clienteResponseDTO = new ClienteResponseDTO();

        clienteResponseDTO.setId( entity.getId() );
        clienteResponseDTO.setClave( entity.getClave() );
        clienteResponseDTO.setNombre( entity.getNombre() );
        clienteResponseDTO.setRazonSocial( entity.getRazonSocial() );
        clienteResponseDTO.setRfc( entity.getRfc() );
        clienteResponseDTO.setDomicilioFiscal( entity.getDomicilioFiscal() );
        clienteResponseDTO.setEmail( entity.getEmail() );
        clienteResponseDTO.setTelefono( entity.getTelefono() );
        clienteResponseDTO.setEstatus( entity.getEstatus() );
        clienteResponseDTO.setCreatedAt( entity.getCreatedAt() );
        clienteResponseDTO.setUpdatedAt( entity.getUpdatedAt() );
        clienteResponseDTO.setCreatedBy( entity.getCreatedBy() );
        clienteResponseDTO.setUpdatedBy( entity.getUpdatedBy() );

        return clienteResponseDTO;
    }

    @Override
    public ClienteEntity toEntity(ClienteRequestDTO requestDTO) {
        if ( requestDTO == null ) {
            return null;
        }

        ClienteEntity clienteEntity = new ClienteEntity();

        clienteEntity.setClave( requestDTO.getClave() );
        clienteEntity.setNombre( requestDTO.getNombre() );
        clienteEntity.setRazonSocial( requestDTO.getRazonSocial() );
        clienteEntity.setRfc( requestDTO.getRfc() );
        clienteEntity.setDomicilioFiscal( requestDTO.getDomicilioFiscal() );
        clienteEntity.setEmail( requestDTO.getEmail() );
        clienteEntity.setTelefono( requestDTO.getTelefono() );

        return clienteEntity;
    }

    @Override
    public void updateEntityFromDTO(ClienteRequestDTO requestDTO, ClienteEntity entity) {
        if ( requestDTO == null ) {
            return;
        }

        entity.setClave( requestDTO.getClave() );
        entity.setNombre( requestDTO.getNombre() );
        entity.setRazonSocial( requestDTO.getRazonSocial() );
        entity.setRfc( requestDTO.getRfc() );
        entity.setDomicilioFiscal( requestDTO.getDomicilioFiscal() );
        entity.setEmail( requestDTO.getEmail() );
        entity.setTelefono( requestDTO.getTelefono() );
    }
}
