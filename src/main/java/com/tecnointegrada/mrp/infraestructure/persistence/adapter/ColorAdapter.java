package com.tecnointegrada.mrp.infraestructure.persistence.adapter;

import com.tecnointegrada.mrp.domain.model.Color;
import com.tecnointegrada.mrp.domain.repository.ColorRepository;
import com.tecnointegrada.mrp.infraestructure.persistence.JpaColorRepository;
import com.tecnointegrada.mrp.infraestructure.persistence.entity.ColorEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ColorAdapter implements ColorRepository {

    private final JpaColorRepository jpaRepository;

    @Override
    public Optional<Color> buscarPorId(Long id) {
        return jpaRepository.findById(id)
                .map(this::mapToDomain);
    }

    @Override
    public Optional<Color> buscarPorNombre(String nombre) {
        return jpaRepository.findByNombre(nombre)
                .map(this::mapToDomain);
    }

    private Color mapToDomain(ColorEntity entity) {
        return new Color(entity.getId(), entity.getNombre());
    }
}
