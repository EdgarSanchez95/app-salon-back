package com.proyecto.app_salon.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UsuarioDTO {

    private Integer idUsuario;
    private String nombre;
    private String email;
    private String clvPassword;
    private String telefono;
    private String rol;
}
