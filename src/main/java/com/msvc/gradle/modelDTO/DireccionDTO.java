package com.msvc.gradle.modelDTO;

import lombok.Data;

@Data
public class DireccionDTO {

	private String calle;
	private Integer numInt;
	private Integer numExt;
	private String colonia;
	private String cp;
	private String municipio;
	private String estado;
	private String pais;
}
