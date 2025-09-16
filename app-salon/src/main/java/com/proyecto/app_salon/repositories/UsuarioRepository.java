package com.proyecto.app_salon.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.app_salon.entities.Usuario;
import java.util.Optional;


public interface UsuarioRepository  extends JpaRepository<Usuario, Integer>{
    // util para login
    Optional<Usuario> findByEmail(String email);
}
