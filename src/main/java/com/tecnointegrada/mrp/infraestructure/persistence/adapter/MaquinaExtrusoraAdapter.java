package com.tecnointegrada.mrp.infraestructure.persistence.adapter;

import com.tecnointegrada.mrp.domain.model.MaquinaExtrusora;
import com.tecnointegrada.mrp.domain.model.Medida;
import com.tecnointegrada.mrp.domain.repository.MaquinaExtrusoraRepository;
import com.tecnointegrada.mrp.infraestructure.persistence.JpaMaquinaExtrusoraRepository;
import com.tecnointegrada.mrp.infraestructure.persistence.entity.MaquinaExtrusoraEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class MaquinaExtrusoraAdapter implements MaquinaExtrusoraRepository {

    private final JpaMaquinaExtrusoraRepository jpaRepository;

    @Override
    public Optional<MaquinaExtrusora> buscarPorNumero(Integer numero) {
        return jpaRepository.findByMaquinaId(numero)
                .map(this::mapToDomain);
    }

    private MaquinaExtrusora mapToDomain(MaquinaExtrusoraEntity entity) {
        Set<Medida> medidasDominio = entity.getMedidasSoportadas().stream()
                .map(m -> new Medida(m.getId(), m.getNombre(), m.getDescripcion()))
                .collect(Collectors.toSet());

        return new MaquinaExtrusora(
                entity.getId(),
                entity.getMaquinaId(),
                entity.getNombre(),
                entity.getCapacidad24h(),
                medidasDominio,
                entity.getEstado()
        );
    }
}
