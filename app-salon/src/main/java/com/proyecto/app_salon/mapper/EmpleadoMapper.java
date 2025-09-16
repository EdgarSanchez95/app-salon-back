package com.proyecto.app_salon.mapper;

import org.modelmapper.ModelMapper;

import com.proyecto.app_salon.dto.EmpleadoDTO;
import com.proyecto.app_salon.entities.Empleado;

public class EmpleadoMapper {

    private EmpleadoMapper() {
        throw new IllegalStateException("No existe un constructor para la clase");
    }

    private static final ModelMapper MAPPER = new ModelMapper();

    public static EmpleadoDTO mapEmpleado(Empleado empleado) {
        return MAPPER.map(empleado, EmpleadoDTO.class);
    }

    public static Empleado mapEmpleadoDTO(EmpleadoDTO empleadoDTO) {
        return MAPPER.map(empleadoDTO, Empleado.class);
    }
}
