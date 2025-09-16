package com.proyecto.app_salon.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.proyecto.app_salon.dto.ServicioDTO;

@Service
public interface ServicioService {

    List<ServicioDTO> listarServicios();
    public ServicioDTO buscarServicioPorId(Integer idServicio);
    public ServicioDTO guardarServicio(ServicioDTO nuevoServicio);
    public ServicioDTO actualizarServicio(Integer idServicio, ServicioDTO actualizacionesServicio);
    public ServicioDTO eliminarServicio(Integer idServicio);
}
