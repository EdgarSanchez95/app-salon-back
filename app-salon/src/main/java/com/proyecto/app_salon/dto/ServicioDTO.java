package com.proyecto.app_salon.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ServicioDTO {

    private Integer idServicio;
    private String nombreServicio;
    private String descripcion;
    private BigDecimal precio;
    private Integer duracionServicio;
}
