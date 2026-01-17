package com.msvc.gradle.modelDTO;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UsuarioRequestDTO {

	@NotBlank
    private String nombre;

    private String paterno;
    private String materno;

    @NotNull
    private LocalDate fechaNacimiento;

    private String genero;
    private String curp;
    private String rfc;

    private DireccionDTO direccion;
}
