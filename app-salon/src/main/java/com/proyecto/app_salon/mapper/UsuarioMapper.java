package com.proyecto.app_salon.mapper;

import org.modelmapper.ModelMapper;

import com.proyecto.app_salon.dto.UsuarioDTO;
import com.proyecto.app_salon.entities.Usuario;

public class UsuarioMapper {

    private UsuarioMapper() {
        throw new IllegalStateException("No existe un constructor para la clase");
    }

    private static final ModelMapper MAPPER = new ModelMapper();

    public static UsuarioDTO mapUsuario(Usuario usuario) {
        return MAPPER.map(usuario, UsuarioDTO.class);
    }

    public static Usuario mapUsuarioDTO(UsuarioDTO usuarioDTO) {
        return MAPPER.map(usuarioDTO, Usuario.class);
    }
}
