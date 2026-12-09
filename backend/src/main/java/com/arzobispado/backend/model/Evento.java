package com.arzobispado.backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

/**
 * Evento cultural asociado a un recinto: conciertos de música sacra,
 * hitos litúrgicos, exposiciones, actividades culturales.
 */
@Entity
@Table(name = "eventos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Evento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "recinto_id", nullable = false)
    private Recinto recinto;

    @Column(nullable = false)
    private String titulo;

    @Column(length = 2000)
    private String descripcion;

    @Column(nullable = false)
    private LocalDate fecha;

    // Ej: "Concierto", "Exposición", "Hito litúrgico", "Actividad cultural"
    private String tipo;
}
