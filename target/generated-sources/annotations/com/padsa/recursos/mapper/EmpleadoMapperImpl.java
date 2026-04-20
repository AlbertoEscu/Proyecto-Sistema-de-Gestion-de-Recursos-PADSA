package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.EmpleadoRequestDTO;
import com.padsa.recursos.dto.EmpleadoResponseDTO;
import com.padsa.recursos.model.entity.CompaniaEntity;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import com.padsa.recursos.model.entity.PerfilEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-20T12:27:46-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.6 (Oracle Corporation)"
)
@Component
public class EmpleadoMapperImpl implements EmpleadoMapper {

    @Override
    public EmpleadoResponseDTO toResponseDTO(EmpleadoEntity entity) {
        if ( entity == null ) {
            return null;
        }

        EmpleadoResponseDTO empleadoResponseDTO = new EmpleadoResponseDTO();

        empleadoResponseDTO.setCompaniaId( entityCompaniaId( entity ) );
        empleadoResponseDTO.setCompaniaClave( entityCompaniaClave( entity ) );
        empleadoResponseDTO.setPerfilId( entityPerfilId( entity ) );
        empleadoResponseDTO.setPerfilClave( entityPerfilClave( entity ) );
        empleadoResponseDTO.setId( entity.getId() );
        empleadoResponseDTO.setClave( entity.getClave() );
        empleadoResponseDTO.setNombreCompleto( entity.getNombreCompleto() );
        empleadoResponseDTO.setCurp( entity.getCurp() );
        empleadoResponseDTO.setRfc( entity.getRfc() );
        empleadoResponseDTO.setTelefono( entity.getTelefono() );
        empleadoResponseDTO.setEmail( entity.getEmail() );
        empleadoResponseDTO.setDireccion( entity.getDireccion() );
        empleadoResponseDTO.setTipoRecurso( entity.getTipoRecurso() );
        empleadoResponseDTO.setNss( entity.getNss() );
        empleadoResponseDTO.setFechaAlta( entity.getFechaAlta() );
        empleadoResponseDTO.setFechaBaja( entity.getFechaBaja() );
        empleadoResponseDTO.setEstatus( entity.getEstatus() );
        empleadoResponseDTO.setCreatedAt( entity.getCreatedAt() );
        empleadoResponseDTO.setUpdatedAt( entity.getUpdatedAt() );
        empleadoResponseDTO.setCreatedBy( entity.getCreatedBy() );
        empleadoResponseDTO.setUpdatedBy( entity.getUpdatedBy() );

        return empleadoResponseDTO;
    }

    @Override
    public EmpleadoEntity toEntity(EmpleadoRequestDTO requestDTO) {
        if ( requestDTO == null ) {
            return null;
        }

        EmpleadoEntity empleadoEntity = new EmpleadoEntity();

        empleadoEntity.setClave( requestDTO.getClave() );
        empleadoEntity.setNombreCompleto( requestDTO.getNombreCompleto() );
        empleadoEntity.setCurp( requestDTO.getCurp() );
        empleadoEntity.setRfc( requestDTO.getRfc() );
        empleadoEntity.setTelefono( requestDTO.getTelefono() );
        empleadoEntity.setEmail( requestDTO.getEmail() );
        empleadoEntity.setDireccion( requestDTO.getDireccion() );
        empleadoEntity.setTipoRecurso( requestDTO.getTipoRecurso() );
        empleadoEntity.setNss( requestDTO.getNss() );
        empleadoEntity.setFechaAlta( requestDTO.getFechaAlta() );
        empleadoEntity.setFechaBaja( requestDTO.getFechaBaja() );

        return empleadoEntity;
    }

    @Override
    public void updateEntityFromDTO(EmpleadoRequestDTO requestDTO, EmpleadoEntity entity) {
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
        entity.setFechaAlta( requestDTO.getFechaAlta() );
        entity.setFechaBaja( requestDTO.getFechaBaja() );
    }

    private Long entityCompaniaId(EmpleadoEntity empleadoEntity) {
        if ( empleadoEntity == null ) {
            return null;
        }
        CompaniaEntity compania = empleadoEntity.getCompania();
        if ( compania == null ) {
            return null;
        }
        Long id = compania.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityCompaniaClave(EmpleadoEntity empleadoEntity) {
        if ( empleadoEntity == null ) {
            return null;
        }
        CompaniaEntity compania = empleadoEntity.getCompania();
        if ( compania == null ) {
            return null;
        }
        String clave = compania.getClave();
        if ( clave == null ) {
            return null;
        }
        return clave;
    }

    private Long entityPerfilId(EmpleadoEntity empleadoEntity) {
        if ( empleadoEntity == null ) {
            return null;
        }
        PerfilEntity perfil = empleadoEntity.getPerfil();
        if ( perfil == null ) {
            return null;
        }
        Long id = perfil.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityPerfilClave(EmpleadoEntity empleadoEntity) {
        if ( empleadoEntity == null ) {
            return null;
        }
        PerfilEntity perfil = empleadoEntity.getPerfil();
        if ( perfil == null ) {
            return null;
        }
        String clave = perfil.getClave();
        if ( clave == null ) {
            return null;
        }
        return clave;
    }
}
