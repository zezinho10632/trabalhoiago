package com.fastcut.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "avaliacoes_barbearias")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class AvaliacaoBarbearia {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @NotNull(message = "Cliente é obrigatório")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Usuario cliente;

    @NotNull(message = "Barbearia é obrigatória")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "barbearia_id", nullable = false)
    private Barbearia barbearia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agendamento_id")
    private Agendamento agendamento;

    @NotNull(message = "Nota é obrigatória")
    @Min(value = 1, message = "Nota deve ser entre 1 e 5")
    @Max(value = 5, message = "Nota deve ser entre 1 e 5")
    @Column(nullable = false)
    private Integer nota;

    @Size(max = 1000, message = "Comentário deve ter no máximo 1000 caracteres")
    @Column(length = 1000)
    private String comentario;

    @CreationTimestamp
    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;

    @UpdateTimestamp
    @Column(name = "data_atualizacao", nullable = false)
    private LocalDateTime dataAtualizacao;

    public boolean temComentario() {
        return comentario != null && !comentario.trim().isEmpty();
    }

    public String getNotaFormatada() {
        return nota != null ? nota + "/5" : "0/5";
    }

    public boolean isNotaPositiva() {
        return nota != null && nota >= 4;
    }

    public boolean isNotaNegativa() {
        return nota != null && nota <= 2;
    }

    public boolean isNotaNeutra() {
        return nota != null && nota == 3;
    }
}