package com.tecnointegrada.mrp.domain.repository;

import com.tecnointegrada.mrp.domain.model.Color;

import java.util.Optional;

public interface ColorRepository {
    Optional<Color> buscarPorId(Long id);
    Optional<Color> buscarPorNombre(String nombre);
}
