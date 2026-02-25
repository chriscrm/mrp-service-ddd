package com.tecnointegrada.mrp.application.dto.response;

import com.tecnointegrada.mrp.domain.model.EstadoOP;

import java.time.LocalDateTime;

public record OrdenProduccionResponse(
        Long id,
        String codigo,
        String maquinaNombre,
        LocalDateTime fechaVigor,
        Integer horasTarget,
        Double horasReales,
        EstadoOP estado,
        String mensaje,
        String creadoPor,
        LocalDateTime fechaCreacion
) {
}
