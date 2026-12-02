package salao.model;

import java.time.LocalDateTime;

public class Agendamento {
    private Cliente cliente;
    private Profissional profissional;
    private Servico servico;
    private LocalDateTime inicio;
    private StatusAgendamento status;

    public Agendamento(Cliente cliente, Profissional profissional, Servico servico,
                       LocalDateTime inicio, StatusAgendamento status) {
        this.cliente = cliente;
        this.profissional = profissional;
        this.servico = servico;
        this.inicio = inicio;
        this.status = status;
    }

    public LocalDateTime getFim() {
        return inicio.plusMinutes(servico.getDuracaoMinutos());
    }

    public double getComissao() {
        return profissional.calcularComissao(servico.getPreco());
    }

    /** Há conflito se for o mesmo profissional, ambos ativos, com horários sobrepostos. */
    public boolean conflitaCom(Agendamento outro) {
        if (profissional != outro.profissional) return false;
        if (status != StatusAgendamento.AGENDADO || outro.status != StatusAgendamento.AGENDADO) return false;
        return inicio.isBefore(outro.getFim()) && outro.inicio.isBefore(getFim());
    }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Profissional getProfissional() { return profissional; }
    public void setProfissional(Profissional profissional) { this.profissional = profissional; }

    public Servico getServico() { return servico; }
    public void setServico(Servico servico) { this.servico = servico; }

    public LocalDateTime getInicio() { return inicio; }
    public void setInicio(LocalDateTime inicio) { this.inicio = inicio; }

    public StatusAgendamento getStatus() { return status; }
    public void setStatus(StatusAgendamento status) { this.status = status; }
}
