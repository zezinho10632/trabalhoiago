package com.fastcut.entities;

import com.fastcut.enums.StatusAgendamento;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "agendamentos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @NotNull(message = "Cliente é obrigatório")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Usuario cliente;

    @NotNull(message = "Barbeiro é obrigatório")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "barbeiro_id", nullable = false)
    private Usuario barbeiro;

    @NotNull(message = "Barbearia é obrigatória")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "barbearia_id", nullable = false)
    private Barbearia barbearia;

    @NotNull(message = "Serviço é obrigatório")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "servico_id", nullable = false)
    private Servico servico;

    @NotNull(message = "Data e hora do agendamento são obrigatórias")
    @Future(message = "Data e hora do agendamento devem ser no futuro")
    @Column(name = "data_hora_agendamento", nullable = false)
    private LocalDateTime dataHoraAgendamento;



    @NotNull(message = "Status é obrigatório")
    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(nullable = false)
    private StatusAgendamento status = StatusAgendamento.AGENDADO;

    @Size(max = 500, message = "Observações devem ter no máximo 500 caracteres")
    @Column(length = 500)
    private String observacoes;

    @CreationTimestamp
    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;

    @UpdateTimestamp
    @Column(name = "data_atualizacao", nullable = false)
    private LocalDateTime dataAtualizacao;

    public boolean podeSerCancelado() {
        return status == StatusAgendamento.AGENDADO || status == StatusAgendamento.CONFIRMADO;
    }

    public boolean podeSerConfirmado() {
        return status == StatusAgendamento.AGENDADO;
    }

    public boolean podeIniciar() {
        return status == StatusAgendamento.CONFIRMADO;
    }

    public boolean podeConcluir() {
        return status == StatusAgendamento.EM_ANDAMENTO;
    }

    public void confirmar() {
        if (!podeSerConfirmado()) {
            throw new IllegalStateException("Agendamento não pode ser confirmado no status atual: " + status);
        }
        this.status = StatusAgendamento.CONFIRMADO;
    }

    public void iniciar() {
        if (!podeIniciar()) {
            throw new IllegalStateException("Agendamento não pode ser iniciado no status atual: " + status);
        }
        this.status = StatusAgendamento.EM_ANDAMENTO;
    }

    public void concluir() {
        if (!podeConcluir()) {
            throw new IllegalStateException("Agendamento não pode ser concluído no status atual: " + status);
        }
        this.status = StatusAgendamento.CONCLUIDO;
    }

    public void cancelar() {
        if (!podeSerCancelado()) {
            throw new IllegalStateException("Agendamento não pode ser cancelado no status atual: " + status);
        }
        this.status = StatusAgendamento.CANCELADO;
    }

    public void marcarNaoCompareceu() {
        if (status != StatusAgendamento.CONFIRMADO && status != StatusAgendamento.AGENDADO) {
            throw new IllegalStateException("Agendamento não pode ser marcado como não compareceu no status atual: " + status);
        }
        this.status = StatusAgendamento.NAO_COMPARECEU;
    }

    public boolean isAtivo() {
        return status != StatusAgendamento.CANCELADO && status != StatusAgendamento.CONCLUIDO && status != StatusAgendamento.NAO_COMPARECEU;
    }

    public String getStatusFormatado() {
        return status != null ? status.getValor() : "";
    }
}