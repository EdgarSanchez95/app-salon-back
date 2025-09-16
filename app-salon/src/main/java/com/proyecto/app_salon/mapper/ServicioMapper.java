package com.proyecto.app_salon.mapper;

import org.modelmapper.ModelMapper;

import com.proyecto.app_salon.dto.ServicioDTO;
import com.proyecto.app_salon.entities.Servicio;

public class ServicioMapper {

    private ServicioMapper() {
        throw new IllegalStateException("No existe un constructor para la clase");
    }

    private static final ModelMapper MAPPER = new ModelMapper();

    public static ServicioDTO mapServicio(Servicio servicio) {
        return MAPPER.map(servicio, ServicioDTO.class);
    }

    public static Servicio mapServicioDTO(ServicioDTO servicioDTO) {
        return MAPPER.map(servicioDTO, Servicio.class);
    }
}
