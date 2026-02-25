package com.tecnointegrada.mrp.infraestructure.persistence;

import com.tecnointegrada.mrp.infraestructure.persistence.entity.MedidaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaMedidaRepository extends JpaRepository<MedidaEntity, Long> {
    Optional<MedidaEntity> findByNombre(String nombre);
}
