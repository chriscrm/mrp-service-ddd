package com.tecnointegrada.mrp.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Medida {
    private Long id;
    private String nombre;
    private String descripcion;
}
