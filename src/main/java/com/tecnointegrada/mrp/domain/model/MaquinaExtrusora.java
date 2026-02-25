package com.tecnointegrada.mrp.domain.model;

import lombok.Getter;

import java.util.HashSet;
import java.util.Set;

@Getter
public class MaquinaExtrusora {
    private final Long id;
    private final Integer maquinaId;
    private final String nombre;
    private final CantidadLibras capacidadPor24Horas;
    private final Set<Medida> medidasSoportadas;
    private final EstadoMaquina estado;

    public MaquinaExtrusora(
            Long id,
            Integer maquinaId,
            String nombre,
            Integer capacidadLbs,
            Set<Medida> medidasSoportadas,
            EstadoMaquina estado) {
        this.id = id;
        this.maquinaId = maquinaId;
        this.nombre = nombre;
        this.capacidadPor24Horas = new CantidadLibras(capacidadLbs);
        this.medidasSoportadas = (medidasSoportadas != null) ? medidasSoportadas : new HashSet<>();
        this.estado = estado;
    }

    /**
     * Valida si esta máquina específica tiene configurada la medida solicitada.
     * Como Medida es una clase, comparamos por ID o por Nombre.
     */
    public boolean soportaMedida(Medida medida) {
        if (medida == null) return false;
        return medidasSoportadas.stream()
                .anyMatch(m -> m.getId().equals(medida.getId()));
    }

    public boolean estaDisponible() {
        return EstadoMaquina.OPERATIVA.equals(this.estado);
    }

}
