package com.example.msnegestioncitas.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "citas")
@Data
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String emailDueno;
    private String nombreMascota;
    private Long mascotaId;
    private String motivo;
    private LocalDateTime fechaCita;

    @Column(updatable = false)
    private LocalDateTime fechaCreacion;

    private boolean notificacionEnviada = false;

    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
    }
}