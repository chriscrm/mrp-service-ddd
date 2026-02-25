package com.tecnointegrada.mrp.infraestructure.persistence.adapter;

import com.tecnointegrada.mrp.domain.model.Medida;
import com.tecnointegrada.mrp.domain.repository.MedidaRepository;
import com.tecnointegrada.mrp.infraestructure.persistence.JpaMedidaRepository;
import com.tecnointegrada.mrp.infraestructure.persistence.entity.MedidaEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class MedidaAdapter implements MedidaRepository {
    private final JpaMedidaRepository jpaRepository;

    @Override
    public Optional<Medida> buscarPorId(Long id) {
        return jpaRepository.findById(id)
                .map(this::mapToDomain);
    }

    @Override
    public Optional<Medida> buscarPorNombre(String nombre) {
        return jpaRepository.findByNombre(nombre)
                .map(this::mapToDomain);
    }

    private Medida mapToDomain(MedidaEntity entity) {
        return new Medida(entity.getId(), entity.getNombre(), entity.getDescripcion());
    }
}
