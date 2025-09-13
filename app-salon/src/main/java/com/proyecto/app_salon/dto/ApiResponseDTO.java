package com.proyecto.app_salon.dto;

import com.proyecto.app_salon.util.Meta;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ApiResponseDTO {

    private Meta meta;
    private Object data;
}
