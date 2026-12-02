package salao.view;

import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JTextField;
import salao.exception.ValidacaoException;
import salao.model.*;
import salao.service.SalaoService;
import salao.util.Validador;

public class PainelProfissionais extends PainelCrud<Profissional> {
    private static final String[] ESPECIALIDADES = {"Cabeleireiro(a)", "Manicure", "Esteticista"};

    private final SalaoService servico;
    private JTextField txtNome;
    private JTextField txtCpf;
    private JTextField txtTelefone;
    private JComboBox<String> cmbEspecialidade;

    public PainelProfissionais(SalaoService servico) {
        super(servico.getProfissionais(),
                new String[]{"Nome", "CPF", "Telefone", "Especialidade", "Comissão"});
        this.servico = servico;
    }

    @Override
    protected Object[] linha(Profissional p) {
        return new Object[]{p.getNome(), Validador.formatarCpf(p.getCpf()),
                Validador.formatarTelefone(p.getTelefone()), p.getEspecialidade(), p.getDescricaoComissao()};
    }

    @Override
    protected JPanel criarFormulario(Profissional p) {
        txtNome = new JTextField(p == null ? "" : p.getNome(), 20);
        txtCpf = new JTextField(p == null ? "" : Validador.formatarCpf(p.getCpf()));
        txtTelefone = new JTextField(p == null ? "" : Validador.formatarTelefone(p.getTelefone()));
        cmbEspecialidade = new JComboBox<>(ESPECIALIDADES);
        if (p != null) {
            cmbEspecialidade.setSelectedItem(p.getEspecialidade());
            cmbEspecialidade.setEnabled(false); // a especialidade não muda depois de cadastrada
        }
        return formulario(new String[]{"Nome:", "CPF:", "Telefone (com DDD):", "Especialidade:"},
                new JComponent[]{txtNome, txtCpf, txtTelefone, cmbEspecialidade});
    }

    @Override
    protected Profissional lerFormulario(Profissional existente) throws ValidacaoException {
        String nome = Validador.texto(txtNome.getText(), "Nome");
        String cpf = Validador.cpf(txtCpf.getText());
        String telefone = Validador.telefone(txtTelefone.getText());
        for (Profissional outro : repositorio.listar()) {
            if (outro != existente && outro.getCpf().equals(cpf)) {
                throw new ValidacaoException("Já existe um profissional cadastrado com este CPF.");
            }
        }
        if (existente != null) {
            existente.setNome(nome);
            existente.setCpf(cpf);
            existente.setTelefone(telefone);
            return existente;
        }
        switch (cmbEspecialidade.getSelectedIndex()) {
            case 0:  return new Cabeleireiro(nome, telefone, cpf);
            case 1:  return new Manicure(nome, telefone, cpf);
            default: return new Esteticista(nome, telefone, cpf);
        }
    }

    @Override
    protected void validarExclusao(Profissional p) throws ValidacaoException {
        if (servico.profissionalTemAgendamentos(p)) {
            throw new ValidacaoException("Este profissional possui agendamentos. Exclua os agendamentos antes.");
        }
    }
}
