package com.tecnointegrada.mrp.infraestructure.rest;

import com.tecnointegrada.mrp.application.dto.request.OrdenProduccionRequest;
import com.tecnointegrada.mrp.application.dto.response.OrdenProduccionResponse;
import com.tecnointegrada.mrp.application.usecase.ConsultarOrdenProduccionUseCase;
import com.tecnointegrada.mrp.application.usecase.CrearOrdenProduccionUseCase;
import com.tecnointegrada.mrp.domain.model.EstadoOP;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ordenes-produccion")
@RequiredArgsConstructor
public class OrdenProduccionController {

    private final CrearOrdenProduccionUseCase crearOrdenUseCase;
    private final ConsultarOrdenProduccionUseCase consultarUseCase;

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody OrdenProduccionRequest request) {
        return new ResponseEntity<>(crearOrdenUseCase.ejecutar(request), HttpStatus.CREATED);
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<OrdenProduccionResponse> obtenerPorCodigo(@PathVariable String codigo) {
        return ResponseEntity.ok(consultarUseCase.porCodigo(codigo));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<OrdenProduccionResponse>> listarPorEstado(@PathVariable EstadoOP estado) {
        return ResponseEntity.ok(consultarUseCase.porEstado(estado));
    }

    @GetMapping
    public ResponseEntity<List<OrdenProduccionResponse>> listarTodas() {
        return ResponseEntity.ok(consultarUseCase.listarTodas());
    }
}
