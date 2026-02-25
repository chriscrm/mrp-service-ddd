package com.tecnointegrada.mrp.infraestructure.persistence.entity;

import com.tecnointegrada.mrp.domain.model.EstadoOP;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "ordenes_produccion", schema = "mrpdb")
@EntityListeners(AuditingEntityListener.class)
@Data
public class OrdenProduccionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codigo", unique = true, nullable = false, length = 50)
    private String codigo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "maquina_id", nullable = false)
    private MaquinaExtrusoraEntity maquina;

    @Column(name = "fecha_entrada_vigor", nullable = false)
    private LocalDateTime fechaEntradaVigor;

    @Column(name = "horas_target", nullable = false)
    private Integer horasTarget;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoOP estado;

    @OneToMany(mappedBy = "orden", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrdenProduccionItemEntity> items;

    @CreatedBy
    @Column(name = "creado_por", updatable = false)
    private String creadoPor;

    @CreatedDate
    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;
}
