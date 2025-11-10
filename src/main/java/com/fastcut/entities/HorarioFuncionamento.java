package com.fastcut.entities;

import com.fastcut.enums.DiaSemana;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(name = "horarios_funcionamento")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class HorarioFuncionamento {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @NotNull(message = "Barbearia é obrigatória")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "barbearia_id", nullable = false)
    private Barbearia barbearia;

    @NotNull(message = "Dia da semana é obrigatório")
    @Enumerated(EnumType.STRING)
    @Column(name = "dia_semana", nullable = false)
    private DiaSemana diaSemana;

    @NotNull(message = "Horário de abertura é obrigatório")
    @Column(name = "horario_abertura", nullable = false)
    private LocalTime horarioAbertura;

    @NotNull(message = "Horário de fechamento é obrigatório")
    @Column(name = "horario_fechamento", nullable = false)
    private LocalTime horarioFechamento;

    @Column(name = "horario_almoco_inicio")
    private LocalTime horarioAlmocoInicio;

    @Column(name = "horario_almoco_fim")
    private LocalTime horarioAlmocoFim;

    @Builder.Default
    @Column(nullable = false)
    private Boolean ativo = true;

    @CreationTimestamp
    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;

    @UpdateTimestamp
    @Column(name = "data_atualizacao", nullable = false)
    private LocalDateTime dataAtualizacao;

    public boolean isAtivo() {
        return ativo != null && ativo;
    }

    public void ativar() {
        this.ativo = true;
    }

    public void desativar() {
        this.ativo = false;
    }

    public boolean temPausaAlmoco() {
        return horarioAlmocoInicio != null && horarioAlmocoFim != null;
    }

    public boolean isHorarioValido() {
        if (horarioAbertura == null || horarioFechamento == null) {
            return false;
        }
        
        // Verifica se o horário de fechamento é após o de abertura
        if (!horarioFechamento.isAfter(horarioAbertura)) {
            return false;
        }
        
        // Se tem pausa para almoço, verifica se os horários são válidos
        if (temPausaAlmoco()) {
            return horarioAlmocoInicio.isAfter(horarioAbertura) && 
                   horarioAlmocoFim.isBefore(horarioFechamento) &&
                   horarioAlmocoFim.isAfter(horarioAlmocoInicio);
        }
        
        return true;
    }

    public String getDiaSemanaFormatado() {
        if (diaSemana == null) {
            return "";
        }
        
        return diaSemana.getDescricao();
    }

    public String getHorarioFormatado() {
        if (!isHorarioValido()) {
            return "Horário inválido";
        }
        
        String horario = horarioAbertura + " às " + horarioFechamento;
        
        if (temPausaAlmoco()) {
            horario += " (Almoço: " + horarioAlmocoInicio + " às " + horarioAlmocoFim + ")";
        }
        
        return horario;
    }
}