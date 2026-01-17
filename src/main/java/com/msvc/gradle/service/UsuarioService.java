package com.msvc.gradle.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.msvc.gradle.model.Usuario;
import com.msvc.gradle.modelDTO.UsuarioRequestDTO;
import com.msvc.gradle.modelDTO.UsuarioResponseDTO;
import com.msvc.gradle.repository.UsuariorRepository;
import com.msvc.gradle.utilities.UsuarioUtilities;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UsuarioService {

    private final UsuariorRepository repository;
    private final UsuarioUtilities utils;

    public UsuarioResponseDTO crear(UsuarioRequestDTO request) {
        Usuario entity = utils.toEntity(request);
        Usuario guardado = repository.save(entity);
        return utils.toResponse(guardado);
    }

    public List<UsuarioResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(utils::toResponse)
                .toList();
    }

    public Optional<UsuarioResponseDTO> obtener(Long id) {
        return repository.findById(id)
                .map(utils::toResponse);
    }

    public Optional<UsuarioResponseDTO> actualizar(Long id, UsuarioRequestDTO request) {
        return repository.findById(id)
                .map(entity -> {
                    Usuario actualizado = utils.toEntity(request);
                    actualizado.setId(id);
                    return utils.toResponse(repository.save(actualizado));
                });
    }

    public boolean eliminar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
