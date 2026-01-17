package com.msvc.gradle.modelDTO;

import java.time.LocalDate;

import lombok.Data;

@Data
public class UsuarioResponseDTO {

	private Long id;
	private String nombre;
	private String paterno;
	private String materno;
	private LocalDate fechaNacimiento;
	private DireccionDTO direccion;

}
