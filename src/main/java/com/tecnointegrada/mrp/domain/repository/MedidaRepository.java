package com.tecnointegrada.mrp.domain.repository;

import com.tecnointegrada.mrp.domain.model.Medida;

import java.util.Optional;

public interface MedidaRepository {
    Optional<Medida> buscarPorId(Long id);
    Optional<Medida> buscarPorNombre(String nombre);
}
