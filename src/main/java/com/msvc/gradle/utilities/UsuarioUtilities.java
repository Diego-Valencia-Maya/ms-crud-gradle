package com.msvc.gradle.utilities;

import org.springframework.stereotype.Component;

import com.msvc.gradle.model.Direccion;
import com.msvc.gradle.model.Usuario;
import com.msvc.gradle.modelDTO.DireccionDTO;
import com.msvc.gradle.modelDTO.UsuarioRequestDTO;
import com.msvc.gradle.modelDTO.UsuarioResponseDTO;

@Component
public class UsuarioUtilities {

	public Usuario toEntity(UsuarioRequestDTO dto) {
        Usuario u = new Usuario();
        u.setNombre(dto.getNombre());
        u.setPaterno(dto.getPaterno());
        u.setMaterno(dto.getMaterno());
        u.setFechaNacimiento(dto.getFechaNacimiento());
        u.setGenero(dto.getGenero());
        u.setCurp(dto.getCurp());
        u.setRfc(dto.getRfc());
        if (dto.getDireccion() != null) {
            u.setDireccion(toDireccion(dto.getDireccion()));
        }
        return u;
    }

    public UsuarioResponseDTO toResponse(Usuario entity) {
        UsuarioResponseDTO dto = new UsuarioResponseDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setPaterno(entity.getPaterno());
        dto.setMaterno(entity.getMaterno());
        dto.setFechaNacimiento(entity.getFechaNacimiento());
        if (entity.getDireccion() != null) {
            dto.setDireccion(toDireccionDTO(entity.getDireccion()));
        }
        return dto;
    }

    private Direccion toDireccion(DireccionDTO dto) {
        Direccion d = new Direccion();
        d.setCalle(dto.getCalle());
        d.setNumInt(dto.getNumInt());
        d.setNumExt(dto.getNumExt());
        d.setColonia(dto.getColonia());
        d.setCp(dto.getCp());
        d.setMunicipio(dto.getMunicipio());
        d.setEstado(dto.getEstado());
        d.setPais(dto.getPais());
        return d;
    }

    private DireccionDTO toDireccionDTO(Direccion direccion) {
        DireccionDTO dto = new DireccionDTO();
        dto.setCalle(direccion.getCalle());
        dto.setNumInt(direccion.getNumInt());
        dto.setNumExt(direccion.getNumExt());
        dto.setColonia(direccion.getColonia());
        dto.setCp(direccion.getCp());
        dto.setMunicipio(direccion.getMunicipio());
        dto.setEstado(direccion.getEstado());
        dto.setPais(direccion.getPais());
        return dto;
    }
}
