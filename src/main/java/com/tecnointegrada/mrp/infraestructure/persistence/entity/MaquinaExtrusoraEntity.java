package com.tecnointegrada.mrp.infraestructure.persistence.entity;

import com.tecnointegrada.mrp.domain.model.EstadoMaquina;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Entity
@Table(name = "maquinas_extrusoras", schema = "mrpdb")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MaquinaExtrusoraEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "maquina_id", unique = true, nullable = false)
    private Integer maquinaId;

    @Column(nullable = false)
    private String nombre;

    @Column(name = "capacidad_24h", nullable = false)
    private Integer capacidad24h;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoMaquina estado;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "maquina_medidas",
            schema = "mrpdb",
            joinColumns = @JoinColumn(name = "maquina_id"),
            inverseJoinColumns = @JoinColumn(name = "medida_id")
    )
    private Set<MedidaEntity> medidasSoportadas;
}
