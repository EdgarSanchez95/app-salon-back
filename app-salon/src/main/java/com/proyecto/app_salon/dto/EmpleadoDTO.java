package com.proyecto.app_salon.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class EmpleadoDTO {

    private Integer idEmpleado;
    private String nombreEmpleado;
    private String especialidad;

}
