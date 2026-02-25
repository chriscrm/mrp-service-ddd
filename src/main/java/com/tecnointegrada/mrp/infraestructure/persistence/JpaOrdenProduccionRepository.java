package com.tecnointegrada.mrp.infraestructure.persistence;

import com.tecnointegrada.mrp.domain.model.EstadoOP;
import com.tecnointegrada.mrp.infraestructure.persistence.entity.OrdenProduccionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface JpaOrdenProduccionRepository extends JpaRepository<OrdenProduccionEntity, Long> {
    Optional<OrdenProduccionEntity> findByCodigo(String codigo);
    List<OrdenProduccionEntity> findByEstado(EstadoOP estado);

    @Query("SELECT COUNT(o) > 0 FROM OrdenProduccionEntity o " +
            "WHERE o.maquina.maquinaId = :maquinaId " +
            "AND CAST(o.fechaEntradaVigor AS date) = CAST(:fecha AS date) " +
            "AND size(o.items) = :cantidadItems " +
            "AND o.estado NOT IN (com.tecnointegrada.mrp.domain.model.EstadoOP.COMPLETADA, " +
            "                     com.tecnointegrada.mrp.domain.model.EstadoOP.RECHAZADA)")
    boolean existsByConfiguracionEnMismoDia(
            @Param("maquinaId") Integer maquinaId,
            @Param("fecha") LocalDateTime fecha,
            @Param("cantidadItems") int cantidadItems);
}
