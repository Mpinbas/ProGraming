package com.orquestador.programming.dto;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Valid

public class Dto {
    Long id;
    String nombre;
    Double calculo;

}
