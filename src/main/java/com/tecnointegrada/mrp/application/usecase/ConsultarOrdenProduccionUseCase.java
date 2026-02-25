package com.tecnointegrada.mrp.application.usecase;

import com.tecnointegrada.mrp.application.dto.response.OrdenProduccionResponse;
import com.tecnointegrada.mrp.domain.exception.CustomException;
import com.tecnointegrada.mrp.domain.model.EstadoOP;
import com.tecnointegrada.mrp.domain.model.OrdenProduccion;
import com.tecnointegrada.mrp.domain.repository.OrdenProduccionRepository;
import com.tecnointegrada.mrp.domain.service.PlanificadorProduccionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ConsultarOrdenProduccionUseCase {

    private final OrdenProduccionRepository ordenRepository;
    private final PlanificadorProduccionService planificadorService;

    @Transactional(readOnly = true)
    public OrdenProduccionResponse porCodigo(String codigo) {
        OrdenProduccion orden = ordenRepository.buscarPorCodigo(codigo)
                .orElseThrow(() -> new CustomException(404, "NOT_FOUND", "No se encontró la orden con código: " + codigo));

        return mapToResponse(orden, "Consulta exitosa");
    }

    @Transactional(readOnly = true)
    public List<OrdenProduccionResponse> porEstado(EstadoOP estado) {
        return ordenRepository.buscarPorEstado(estado).stream()
                .map(orden -> mapToResponse(orden, "Listado por estado: " + estado))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<OrdenProduccionResponse> listarTodas() {
        return ordenRepository.buscarTodas().stream()
                .map(orden -> mapToResponse(orden, "Listado general de órdenes"))
                .collect(Collectors.toList());
    }

    private OrdenProduccionResponse mapToResponse(OrdenProduccion orden, String mensaje) {
        PlanificadorProduccionService.ReportePlanificacion reporte = planificadorService.analizarCapacidad(orden);

        return new OrdenProduccionResponse(
                orden.getId(),
                orden.getCodigo(),
                orden.getMaquina().getNombre(),
                orden.getFechaEntradaVigor(),
                orden.getHorasObjetivo(),
                reporte.horasReales(),
                orden.getEstado(),
                mensaje,
                orden.getCreadoPor(),
                orden.getFechaCreacion()
        );
    }

}
