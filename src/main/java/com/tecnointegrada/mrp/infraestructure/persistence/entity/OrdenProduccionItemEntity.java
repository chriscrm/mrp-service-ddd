package com.tecnointegrada.mrp.infraestructure.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "orden_produccion_items", schema = "mrpdb")
@Data
public class OrdenProduccionItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "orden_id", nullable = false)
    private OrdenProduccionEntity orden;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medida_id", nullable = false)
    private MedidaEntity medida;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "color_id", nullable = false)
    private ColorEntity color;

    @Column(nullable = false)
    private Integer libras;

}
