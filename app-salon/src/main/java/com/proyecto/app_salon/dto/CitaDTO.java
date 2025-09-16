package com.proyecto.app_salon.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CitaDTO {

    private Integer idCita;
    private Integer idUsuario;
    private Integer idServicio;
    private Integer idEmpleado;
    private LocalDateTime fechaHora;
    private String estado;
}
