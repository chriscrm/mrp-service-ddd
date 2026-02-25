package com.tecnointegrada.mrp.infraestructure.persistence;

import com.tecnointegrada.mrp.infraestructure.persistence.entity.MaquinaExtrusoraEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaMaquinaExtrusoraRepository extends JpaRepository<MaquinaExtrusoraEntity, Long> {
    Optional<MaquinaExtrusoraEntity> findByMaquinaId(Integer maquinaId);
}
