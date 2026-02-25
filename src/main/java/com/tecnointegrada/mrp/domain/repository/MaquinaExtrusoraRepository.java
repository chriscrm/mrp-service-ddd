package com.tecnointegrada.mrp.domain.repository;

import com.tecnointegrada.mrp.domain.model.MaquinaExtrusora;

import java.util.Optional;

public interface MaquinaExtrusoraRepository {
    Optional<MaquinaExtrusora> buscarPorNumero(Integer numero);
}
