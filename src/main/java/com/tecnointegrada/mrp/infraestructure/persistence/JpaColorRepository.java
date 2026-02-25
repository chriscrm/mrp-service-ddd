package com.tecnointegrada.mrp.infraestructure.persistence;

import com.tecnointegrada.mrp.infraestructure.persistence.entity.ColorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaColorRepository extends JpaRepository<ColorEntity, Long> {
    Optional<ColorEntity> findByNombre(String nombre);
}
