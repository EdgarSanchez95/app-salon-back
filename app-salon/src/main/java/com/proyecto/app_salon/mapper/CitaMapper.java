package com.proyecto.app_salon.mapper;

import com.proyecto.app_salon.dto.CitaDTO;
import com.proyecto.app_salon.entities.Cita;
import com.proyecto.app_salon.entities.Empleado;
import com.proyecto.app_salon.entities.Servicio;
import com.proyecto.app_salon.entities.Usuario;
import com.proyecto.app_salon.repositories.EmpleadoRepository;
import com.proyecto.app_salon.repositories.ServicioRepository;
import com.proyecto.app_salon.repositories.UsuarioRepository;

public class CitaMapper {

    private CitaMapper(){
        throw new IllegalStateException("No existe un constructor para la clase");
    }

    public static CitaDTO mapCita(Cita cita) {
        CitaDTO dto = new CitaDTO();
        dto.setIdCita(cita.getIdCita());
        dto.setIdUsuario(cita.getUsuario().getIdUsuario());
        dto.setIdServicio(cita.getServicio().getIdServicio());
        dto.setIdEmpleado(
            cita.getEmpleado() != null ? cita.getEmpleado().getIdEmpleado() : null
        );
        dto.setFechaHora(cita.getFechaHora());
        dto.setEstado(cita.getEstado());
        return dto;
    }

    public static Cita mapCitaDTO(
        CitaDTO dto,
        UsuarioRepository usuarioRepo,
        ServicioRepository servicioRepo,
        EmpleadoRepository empleadoRepo) {
            Cita cita = new Cita();
            cita.setIdCita(dto.getIdCita());
            cita.setFechaHora(dto.getFechaHora());
            cita.setEstado(dto.getEstado());

            //buscar y asignar usuario
            Usuario usuario = usuarioRepo.findById(dto.getIdUsuario())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
                cita.setUsuario(usuario);

            //buscar y asignar servicio
            Servicio servicio = servicioRepo.findById(dto.getIdServicio())
                    .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));
                cita.setServicio(servicio);

            //buscar y asignar empleado si existe
            if (dto.getIdEmpleado() != null) {
                Empleado empleado = empleadoRepo.findById(dto.getIdEmpleado())
                        .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
                    cita.setEmpleado(empleado);
            }
            return cita;
        }
}
