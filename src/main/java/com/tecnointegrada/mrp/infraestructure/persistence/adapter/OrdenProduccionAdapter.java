package com.tecnointegrada.mrp.infraestructure.persistence.adapter;

import com.tecnointegrada.mrp.domain.model.*;
import com.tecnointegrada.mrp.domain.repository.OrdenProduccionRepository;
import com.tecnointegrada.mrp.infraestructure.persistence.JpaColorRepository;
import com.tecnointegrada.mrp.infraestructure.persistence.JpaMaquinaExtrusoraRepository;
import com.tecnointegrada.mrp.infraestructure.persistence.JpaMedidaRepository;
import com.tecnointegrada.mrp.infraestructure.persistence.JpaOrdenProduccionRepository;
import com.tecnointegrada.mrp.infraestructure.persistence.entity.OrdenProduccionEntity;
import com.tecnointegrada.mrp.infraestructure.persistence.entity.OrdenProduccionItemEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class OrdenProduccionAdapter implements OrdenProduccionRepository {

    private final JpaOrdenProduccionRepository jpaRepository;
    private final JpaMaquinaExtrusoraRepository jpaMaquinaRepository;
    private final JpaMedidaRepository jpaMedidaRepository;
    private final JpaColorRepository jpaColorRepository;

    @Override
    public OrdenProduccion guardar(OrdenProduccion orden) {
        // 1. Mapeo de Dominio a Entidad Maestra
        OrdenProduccionEntity entity = new OrdenProduccionEntity();
        entity.setCodigo(orden.getCodigo());
        entity.setFechaEntradaVigor(orden.getFechaEntradaVigor());
        entity.setHorasTarget(orden.getHorasObjetivo());
        entity.setEstado(orden.getEstado());
        entity.setMaquina(jpaMaquinaRepository.getReferenceById(orden.getMaquina().getId()));
        entity.setCreadoPor(orden.getCreadoPor());
        entity.setFechaCreacion(orden.getFechaCreacion());

        // 2. Mapeo de Items (Detalle)
        List<OrdenProduccionItemEntity> itemEntities = orden.getItems().stream().map(item -> {
            OrdenProduccionItemEntity itemEntity = new OrdenProduccionItemEntity();
            itemEntity.setOrden(entity);
            itemEntity.setMedida(jpaMedidaRepository.getReferenceById(item.getMedida().getId()));
            itemEntity.setColor(jpaColorRepository.getReferenceById(item.getColor().getId()));
            itemEntity.setLibras(item.getCantidad().valor());
            return itemEntity;
        }).collect(Collectors.toList());

        entity.setItems(itemEntities);
        OrdenProduccionEntity guardada = jpaRepository.save(entity);

        return mapToDomain(guardada);
    }

    @Override
    public boolean existeOrdenSimilar(Integer maquinaIdNegocio, LocalDateTime fecha, int cantidadItems) {
        return jpaRepository.existsByConfiguracionEnMismoDia(maquinaIdNegocio, fecha, cantidadItems);
    }

    @Override
    public Optional<OrdenProduccion> buscarPorCodigo(String codigo) {
        return jpaRepository.findByCodigo(codigo).map(this::mapToDomain);
    }

    @Override
    public List<OrdenProduccion> buscarPorEstado(EstadoOP estado) {
        return jpaRepository.findByEstado(estado).stream()
                .map(this::mapToDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<OrdenProduccion> buscarTodas() {
        return jpaRepository.findAll().stream()
                .map(this::mapToDomain)
                .collect(Collectors.toList());
    }

    private OrdenProduccion mapToDomain(OrdenProduccionEntity entity) {
        MaquinaExtrusora maquina = new MaquinaExtrusora(
                entity.getMaquina().getId(),
                entity.getMaquina().getMaquinaId(),
                entity.getMaquina().getNombre(),
                entity.getMaquina().getCapacidad24h(),
                entity.getMaquina().getMedidasSoportadas().stream()
                        .map(m -> new Medida(m.getId(), m.getNombre(), m.getDescripcion()))
                        .collect(Collectors.toSet()),
                entity.getMaquina().getEstado()
        );

        OrdenProduccion orden = new OrdenProduccion(
                entity.getId(),
                entity.getCodigo(),
                maquina,
                entity.getFechaEntradaVigor(),
                entity.getHorasTarget(),
                entity.getEstado(),
                entity.getCreadoPor(),
                entity.getFechaCreacion()
        );

        entity.getItems().forEach(itemEntity -> {
            Medida medida = new Medida(itemEntity.getMedida().getId(), itemEntity.getMedida().getNombre(), itemEntity.getMedida().getDescripcion());
            Color color = new Color(itemEntity.getColor().getId(), itemEntity.getColor().getNombre());
            orden.agregarItem(medida, color, itemEntity.getLibras());
        });

        return orden;
    }
}
