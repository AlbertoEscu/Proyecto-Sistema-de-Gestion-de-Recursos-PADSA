package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.LiderPorCompaniaRequestDTO;
import com.padsa.recursos.dto.LiderPorCompaniaResponseDTO;
import com.padsa.recursos.model.entity.CompaniaEntity;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import com.padsa.recursos.model.entity.LiderPorCompaniaEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-20T12:27:46-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.6 (Oracle Corporation)"
)
@Component
public class LiderPorCompaniaMapperImpl implements LiderPorCompaniaMapper {

    @Override
    public LiderPorCompaniaResponseDTO toResponseDTO(LiderPorCompaniaEntity entity) {
        if ( entity == null ) {
            return null;
        }

        LiderPorCompaniaResponseDTO liderPorCompaniaResponseDTO = new LiderPorCompaniaResponseDTO();

        liderPorCompaniaResponseDTO.setEmpleadoId( entityEmpleadoId( entity ) );
        liderPorCompaniaResponseDTO.setEmpleadoClave( entityEmpleadoClave( entity ) );
        liderPorCompaniaResponseDTO.setCompaniaId( entityCompaniaId( entity ) );
        liderPorCompaniaResponseDTO.setCompaniaClave( entityCompaniaClave( entity ) );
        liderPorCompaniaResponseDTO.setId( entity.getId() );
        liderPorCompaniaResponseDTO.setClave( entity.getClave() );
        liderPorCompaniaResponseDTO.setTipoLider( entity.getTipoLider() );
        liderPorCompaniaResponseDTO.setEstatus( entity.getEstatus() );
        liderPorCompaniaResponseDTO.setCreatedAt( entity.getCreatedAt() );
        liderPorCompaniaResponseDTO.setUpdatedAt( entity.getUpdatedAt() );
        liderPorCompaniaResponseDTO.setCreatedBy( entity.getCreatedBy() );
        liderPorCompaniaResponseDTO.setUpdatedBy( entity.getUpdatedBy() );

        return liderPorCompaniaResponseDTO;
    }

    @Override
    public LiderPorCompaniaEntity toEntity(LiderPorCompaniaRequestDTO requestDTO) {
        if ( requestDTO == null ) {
            return null;
        }

        LiderPorCompaniaEntity liderPorCompaniaEntity = new LiderPorCompaniaEntity();

        liderPorCompaniaEntity.setClave( requestDTO.getClave() );
        liderPorCompaniaEntity.setTipoLider( requestDTO.getTipoLider() );

        return liderPorCompaniaEntity;
    }

    @Override
    public void updateEntityFromDTO(LiderPorCompaniaRequestDTO requestDTO, LiderPorCompaniaEntity entity) {
        if ( requestDTO == null ) {
            return;
        }

        entity.setClave( requestDTO.getClave() );
        entity.setTipoLider( requestDTO.getTipoLider() );
    }

    private Long entityEmpleadoId(LiderPorCompaniaEntity liderPorCompaniaEntity) {
        if ( liderPorCompaniaEntity == null ) {
            return null;
        }
        EmpleadoEntity empleado = liderPorCompaniaEntity.getEmpleado();
        if ( empleado == null ) {
            return null;
        }
        Long id = empleado.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityEmpleadoClave(LiderPorCompaniaEntity liderPorCompaniaEntity) {
        if ( liderPorCompaniaEntity == null ) {
            return null;
        }
        EmpleadoEntity empleado = liderPorCompaniaEntity.getEmpleado();
        if ( empleado == null ) {
            return null;
        }
        String clave = empleado.getClave();
        if ( clave == null ) {
            return null;
        }
        return clave;
    }

    private Long entityCompaniaId(LiderPorCompaniaEntity liderPorCompaniaEntity) {
        if ( liderPorCompaniaEntity == null ) {
            return null;
        }
        CompaniaEntity compania = liderPorCompaniaEntity.getCompania();
        if ( compania == null ) {
            return null;
        }
        Long id = compania.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityCompaniaClave(LiderPorCompaniaEntity liderPorCompaniaEntity) {
        if ( liderPorCompaniaEntity == null ) {
            return null;
        }
        CompaniaEntity compania = liderPorCompaniaEntity.getCompania();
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
