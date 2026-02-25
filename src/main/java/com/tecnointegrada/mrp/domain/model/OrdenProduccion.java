package com.tecnointegrada.mrp.domain.model;

import com.tecnointegrada.mrp.domain.exception.CustomException;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Getter
public class OrdenProduccion {
    private Long id;
    private String codigo;
    private final MaquinaExtrusora maquina;
    private final LocalDateTime fechaEntradaVigor;
    private final Integer horasObjetivo;
    private EstadoOP estado;
    private final List<ItemProyeccion> items = new ArrayList<>();
    private final String creadoPor;
    private final LocalDateTime fechaCreacion;

    public OrdenProduccion(Long id, MaquinaExtrusora maquina, LocalDateTime fechaEntradaVigor, Integer horasObjetivo, String creadoPor) {
        this.id = id;
        this.maquina = maquina;
        this.fechaEntradaVigor = fechaEntradaVigor;
        this.horasObjetivo = (horasObjetivo != null) ? horasObjetivo : 48;
        this.estado = EstadoOP.PLANIFICACION;
        this.codigo = generarCodigoUnico();
        this.creadoPor = creadoPor;
        this.fechaCreacion = LocalDateTime.now();
    }

    public OrdenProduccion(Long id, String codigo, MaquinaExtrusora maquina, LocalDateTime fechaEntradaVigor, Integer horasObjetivo, EstadoOP estado, String creadoPor, LocalDateTime fechaCreacion) {
        this.id = id;
        this.codigo = codigo;
        this.maquina = maquina;
        this.fechaEntradaVigor = fechaEntradaVigor;
        this.horasObjetivo = horasObjetivo;
        this.estado = estado;
        this.creadoPor = creadoPor;
        this.fechaCreacion = fechaCreacion;
    }

    private String generarCodigoUnico() {
        String fechaPart = fechaEntradaVigor.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String maquinaNum = maquina.getNombre().replaceAll("[^0-9]", "");
        int semilla = (fechaEntradaVigor.getMinute() * 60) + fechaEntradaVigor.getSecond();
        String hexPart = Integer.toHexString(semilla).toUpperCase();

        return fechaPart + maquinaNum + horasObjetivo + hexPart;
    }

    public void agregarItem(Medida medida, Color color, Integer libras) {
        if (!maquina.soportaMedida(medida)) {
            throw new CustomException(
                    400,
                    "MEDIDA_NO_SOPORTADA",
                    "La máquina " + maquina.getNombre() + " no soporta la medida " + medida.getNombre()
            );
        }
        this.items.add(new ItemProyeccion(medida, color, new CantidadLibras(libras)));
    }

    public CantidadLibras calcularLibrasTotales() {
        Integer totalLibras = items.stream()
                .map(item -> item.getCantidad().valor())
                .reduce(0, Integer::sum);
        return new CantidadLibras(totalLibras);
    }

    public List<ItemProyeccion> getItems() {
        return Collections.unmodifiableList(items);
    }
}
