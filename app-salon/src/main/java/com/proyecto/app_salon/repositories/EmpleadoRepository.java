package com.proyecto.app_salon.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.app_salon.entities.Empleado;

public interface EmpleadoRepository extends JpaRepository<Empleado, Integer>{

}
