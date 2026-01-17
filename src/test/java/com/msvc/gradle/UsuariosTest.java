package com.msvc.gradle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.msvc.gradle.model.Usuario;
import com.msvc.gradle.modelDTO.UsuarioRequestDTO;
import com.msvc.gradle.modelDTO.UsuarioResponseDTO;
import com.msvc.gradle.repository.UsuariorRepository;
import com.msvc.gradle.service.UsuarioService;
import com.msvc.gradle.utilities.UsuarioUtilities;


@ExtendWith(MockitoExtension.class)
class UsuariosTest {

	 @Mock
	    private UsuariorRepository repository;

	    @Mock
	    private UsuarioUtilities utils;

	    @InjectMocks
	    private UsuarioService service;

	    @Test
	    void crearUsuario() {
	        UsuarioRequestDTO request = new UsuarioRequestDTO();
	        request.setNombre("Mario");

	        Usuario entity = new Usuario();
	        entity.setId(1L);
	        entity.setNombre("Mario");

	        UsuarioResponseDTO responseDTO = new UsuarioResponseDTO();
	        responseDTO.setId(1L);
	        responseDTO.setNombre("Mario");
	        when(utils.toEntity(request)).thenReturn(entity);
	        when(repository.save(entity)).thenReturn(entity);
	        when(utils.toResponse(entity)).thenReturn(responseDTO);
	        UsuarioResponseDTO resultado = service.crear(request);
	        assertNotNull(resultado);
	        assertEquals(1L, resultado.getId());
	        assertEquals("Mario", resultado.getNombre());

	        verify(repository).save(entity);
	    }

	    @Test
	    void obtenerUsuario() {
	        Usuario entity = new Usuario();
	        entity.setId(1L);
	        UsuarioResponseDTO dto = new UsuarioResponseDTO();
	        dto.setId(1L);
	        when(repository.findById(1L)).thenReturn(Optional.of(entity));
	        when(utils.toResponse(entity)).thenReturn(dto);

	        Optional<UsuarioResponseDTO> resultado = service.obtener(1L);

	        assertTrue(resultado.isPresent());
	        assertEquals(1L, resultado.get().getId());
	    }

}
