package com.msvc.gradle.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.msvc.gradle.model.Usuario;

public interface UsuariorRepository extends JpaRepository<Usuario, Long> {

}
