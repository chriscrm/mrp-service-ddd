package com.tecnointegrada.mrp.domain.service;

import com.tecnointegrada.mrp.domain.model.OrdenProduccion;

public class PlanificadorProduccionService {
    /**
     * Calcula los tiempos estimados basados en la capacidad de la máquina.
     * Si la producción excede las 24h, genera una alerta.
     */
    public ReportePlanificacion analizarCapacidad(OrdenProduccion orden) {
        int totalLibras = orden.calcularLibrasTotales().valor();
        int capacidad24h = orden.getMaquina().getCapacidadPor24Horas().valor();
        int targetHoras = orden.getHorasObjetivo();

        double horasReales = (double) (totalLibras * 24) / capacidad24h;

        boolean requiereAtencion = false;
        String mensaje = "Planificación adecuada para la ventana de " + targetHoras + "h.";

        if (horasReales > targetHoras) {
            requiereAtencion = true;
            mensaje = String.format("Alerta: Te has pasado por %.1f horas del target de %dh.",
                    (horasReales - targetHoras), targetHoras);
        } else if (horasReales < (targetHoras - 6)) {
            mensaje = String.format("Aviso: Tienes %.1f horas disponibles en esta planificación de %dh.",
                    (targetHoras - horasReales), targetHoras);
        }

        return new ReportePlanificacion(horasReales, targetHoras, requiereAtencion, mensaje);
    }

    public record ReportePlanificacion(
            double horasReales,
            int horasTarget,
            boolean alerta,
            String mensaje
    ) {}
}
