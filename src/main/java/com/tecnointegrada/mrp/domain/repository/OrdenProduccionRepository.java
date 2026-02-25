package com.tecnointegrada.mrp.domain.repository;

import com.tecnointegrada.mrp.domain.model.EstadoOP;
import com.tecnointegrada.mrp.domain.model.OrdenProduccion;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface OrdenProduccionRepository {
    OrdenProduccion guardar(OrdenProduccion orden);

    // Para la validación de duplicados
    boolean existeOrdenSimilar(Integer maquinaIdNegocio, LocalDateTime fecha, int cantidadItems);

    // Para las consultas GET
    Optional<OrdenProduccion> buscarPorCodigo(String codigo);
    List<OrdenProduccion> buscarPorEstado(EstadoOP estado);
    List<OrdenProduccion> buscarTodas();
}
