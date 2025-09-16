package com.proyecto.app_salon.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.app_salon.entities.Servicio;

public interface ServicioRepository extends JpaRepository<Servicio, Integer>{
    
}
