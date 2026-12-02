package salao.view;

import java.time.LocalDateTime;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JTextField;
import salao.exception.ValidacaoException;
import salao.model.*;
import salao.service.SalaoService;
import salao.util.Validador;

public class PainelAgendamentos extends PainelCrud<Agendamento> {
    private final SalaoService servico;
    private JComboBox<Cliente> cmbCliente;
    private JComboBox<Profissional> cmbProfissional;
    private JComboBox<Servico> cmbServico;
    private JTextField txtDataHora;
    private JComboBox<StatusAgendamento> cmbStatus;

    public PainelAgendamentos(SalaoService servico) {
        super(servico.getAgendamentos(),
                new String[]{"Início", "Término", "Cliente", "Profissional", "Serviço", "Valor", "Comissão", "Status"});
        this.servico = servico;
    }

    @Override
    protected Object[] linha(Agendamento a) {
        return new Object[]{a.getInicio().format(Validador.FORMATO_DATA_HORA),
                a.getFim().format(Validador.FORMATO_DATA_HORA),
                a.getCliente(), a.getProfissional(), a.getServico(),
                Validador.moeda(a.getServico().getPreco()), Validador.moeda(a.getComissao()), a.getStatus()};
    }

    @Override
    protected JPanel criarFormulario(Agendamento a) {
        cmbCliente = new JComboBox<>(servico.getClientes().listar().toArray(new Cliente[0]));
        cmbProfissional = new JComboBox<>(servico.getProfissionais().listar().toArray(new Profissional[0]));
        cmbServico = new JComboBox<>(servico.getServicos().listar().toArray(new Servico[0]));
        cmbStatus = new JComboBox<>(StatusAgendamento.values());
        txtDataHora = new JTextField(20);
        if (a != null) {
            cmbCliente.setSelectedItem(a.getCliente());
            cmbProfissional.setSelectedItem(a.getProfissional());
            cmbServico.setSelectedItem(a.getServico());
            cmbStatus.setSelectedItem(a.getStatus());
            txtDataHora.setText(a.getInicio().format(Validador.FORMATO_DATA_HORA));
        }
        return formulario(
                new String[]{"Cliente:", "Profissional:", "Serviço:", "Início (dd/MM/aaaa HH:mm):", "Status:"},
                new JComponent[]{cmbCliente, cmbProfissional, cmbServico, txtDataHora, cmbStatus});
    }

    @Override
    protected Agendamento lerFormulario(Agendamento existente) throws ValidacaoException {
        Cliente cliente = (Cliente) cmbCliente.getSelectedItem();
        Profissional profissional = (Profissional) cmbProfissional.getSelectedItem();
        Servico servicoEscolhido = (Servico) cmbServico.getSelectedItem();
        if (cliente == null || profissional == null || servicoEscolhido == null) {
            throw new ValidacaoException("Cadastre ao menos um cliente, um profissional e um serviço antes de agendar.");
        }
        LocalDateTime inicio = Validador.dataHora(txtDataHora.getText());
        StatusAgendamento status = (StatusAgendamento) cmbStatus.getSelectedItem();

        Agendamento candidato = new Agendamento(cliente, profissional, servicoEscolhido, inicio, status);
        servico.validarAgendamento(candidato, existente);

        if (existente == null) {
            return candidato;
        }
        existente.setCliente(cliente);
        existente.setProfissional(profissional);
        existente.setServico(servicoEscolhido);
        existente.setInicio(inicio);
        existente.setStatus(status);
        return existente;
    }
}
