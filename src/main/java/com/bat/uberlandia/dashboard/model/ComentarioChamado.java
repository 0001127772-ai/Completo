package com.bat.uberlandia.dashboard.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "comentarios_chamado")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ComentarioChamado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "chamado_id", nullable = false)
    @ToString.Exclude
    private Chamado chamado;

    @Column(length = 120)
    private String autor;

    @NotBlank
    @Column(nullable = false, length = 1000)
    private String texto;

    private LocalDateTime dataEnvio;

    @PrePersist
    public void prePersist() {
        if (dataEnvio == null) {
            dataEnvio = LocalDateTime.now();
        }
    }
}
