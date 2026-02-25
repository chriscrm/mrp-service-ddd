package com.tecnointegrada.mrp.application.usecase;

import com.tecnointegrada.mrp.application.dto.request.OrdenProduccionRequest;
import com.tecnointegrada.mrp.application.dto.response.OrdenProduccionResponse;
import com.tecnointegrada.mrp.domain.exception.CustomException;
import com.tecnointegrada.mrp.domain.model.Color;
import com.tecnointegrada.mrp.domain.model.MaquinaExtrusora;
import com.tecnointegrada.mrp.domain.model.Medida;
import com.tecnointegrada.mrp.domain.model.OrdenProduccion;
import com.tecnointegrada.mrp.domain.repository.ColorRepository;
import com.tecnointegrada.mrp.domain.repository.MaquinaExtrusoraRepository;
import com.tecnointegrada.mrp.domain.repository.MedidaRepository;
import com.tecnointegrada.mrp.domain.repository.OrdenProduccionRepository;
import com.tecnointegrada.mrp.domain.service.PlanificadorProduccionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CrearOrdenProduccionUseCase {

    private final OrdenProduccionRepository ordenRepository;
    private final MaquinaExtrusoraRepository maquinaRepository;
    private final MedidaRepository medidaRepository;
    private final ColorRepository colorRepository;
    private final PlanificadorProduccionService planificadorService;

    @Transactional
    public OrdenProduccionResponse ejecutar(OrdenProduccionRequest request) {
        MaquinaExtrusora maquina = maquinaRepository.buscarPorNumero(request.maquinaExtrusora())
                .orElseThrow(() -> new CustomException(404, "NOT_FOUND", "Máquina no encontrada: " + request.maquinaExtrusora()));

        boolean esDuplicada = ordenRepository.existeOrdenSimilar(
                request.maquinaExtrusora(),
                request.fechaVigor(),
                request.items().size()
        );

        if (esDuplicada) {
            throw new CustomException(400, "ORDEN_DUPLICADA",
                    "Ya existe una orden para la Máquina " + request.maquinaExtrusora() +
                            " programada para el " + request.fechaVigor() + " con " + request.items().size() + " ítems.");
        }

        OrdenProduccion nuevaOrden = new OrdenProduccion(null, maquina, request.fechaVigor(), request.horasTarget(), request.creadoPor());

        for (OrdenProduccionRequest.ItemRequest itemReq : request.items()) {

            Medida medida = medidaRepository.buscarPorNombre(itemReq.medida())
                    .orElseThrow(() -> new CustomException(404, "NOT_FOUND", "Medida no encontrada: " + itemReq.medida()));

            Color color = colorRepository.buscarPorNombre(itemReq.color())
                    .orElseThrow(() -> new CustomException(404, "NOT_FOUND", "Color no encontrado: " + itemReq.color()));

            nuevaOrden.agregarItem(medida, color, itemReq.libras());
        }

        PlanificadorProduccionService.ReportePlanificacion reporte = planificadorService.analizarCapacidad(nuevaOrden);
        if (reporte.alerta()) {
            throw new CustomException(400, "EXCESO_CAPACIDAD", reporte.mensaje());
        }

        OrdenProduccion ordenGuardada = ordenRepository.guardar(nuevaOrden);

        return new OrdenProduccionResponse(
                ordenGuardada.getId(),
                ordenGuardada.getCodigo(),
                ordenGuardada.getMaquina().getNombre(),
                ordenGuardada.getFechaEntradaVigor(),
                ordenGuardada.getHorasObjetivo(),
                reporte.horasReales(),
                ordenGuardada.getEstado(),
                "Orden creada exitosamente",
                ordenGuardada.getCreadoPor(),
                ordenGuardada.getFechaCreacion()
        );
    }

}
