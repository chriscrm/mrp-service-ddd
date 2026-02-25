package com.tecnointegrada.mrp.domain.model;

import com.tecnointegrada.mrp.domain.exception.CustomException;

public record CantidadLibras(Integer valor) {
    public CantidadLibras {
        if (valor == null || valor <= 0) {
            throw new CustomException(400, "VALOR_INVALIDO", "La cantidad de libras debe ser mayor a cero");
        }
    }

    public CantidadLibras sumar(CantidadLibras otra) {
        return new CantidadLibras(this.valor + otra.valor());
    }
}
