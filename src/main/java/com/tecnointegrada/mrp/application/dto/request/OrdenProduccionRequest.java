package com.tecnointegrada.mrp.application.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.util.List;

public record OrdenProduccionRequest(
        @JsonProperty("maquinaExtrusora") Integer maquinaExtrusora,
        @JsonProperty("fechaVigor") LocalDateTime fechaVigor,
        @JsonProperty("horasTarget") Integer horasTarget,
        @JsonProperty("creadoPor") String creadoPor,
        @JsonProperty("items") List<ItemRequest> items
) {
    public record ItemRequest(
            @JsonProperty("medida") String medida,
            @JsonProperty("color") String color,
            @JsonProperty("libras") Integer libras
    ) {}
}
