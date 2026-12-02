package salao.view;

import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JTextField;
import salao.exception.ValidacaoException;
import salao.model.Cliente;
import salao.service.SalaoService;
import salao.util.Validador;

public class PainelClientes extends PainelCrud<Cliente> {
    private final SalaoService servico;
    private JTextField txtNome;
    private JTextField txtCpf;
    private JTextField txtTelefone;

    public PainelClientes(SalaoService servico) {
        super(servico.getClientes(), new String[]{"Nome", "CPF", "Telefone"});
        this.servico = servico;
    }

    @Override
    protected Object[] linha(Cliente c) {
        return new Object[]{c.getNome(), Validador.formatarCpf(c.getCpf()), Validador.formatarTelefone(c.getTelefone())};
    }

    @Override
    protected JPanel criarFormulario(Cliente c) {
        txtNome = new JTextField(c == null ? "" : c.getNome(), 20);
        txtCpf = new JTextField(c == null ? "" : Validador.formatarCpf(c.getCpf()));
        txtTelefone = new JTextField(c == null ? "" : Validador.formatarTelefone(c.getTelefone()));
        return formulario(new String[]{"Nome:", "CPF:", "Telefone (com DDD):"},
                new JComponent[]{txtNome, txtCpf, txtTelefone});
    }

    @Override
    protected Cliente lerFormulario(Cliente existente) throws ValidacaoException {
        String nome = Validador.texto(txtNome.getText(), "Nome");
        String cpf = Validador.cpf(txtCpf.getText());
        String telefone = Validador.telefone(txtTelefone.getText());
        for (Cliente outro : repositorio.listar()) {
            if (outro != existente && outro.getCpf().equals(cpf)) {
                throw new ValidacaoException("Já existe um cliente cadastrado com este CPF.");
            }
        }
        if (existente == null) {
            return new Cliente(nome, telefone, cpf);
        }
        existente.setNome(nome);
        existente.setCpf(cpf);
        existente.setTelefone(telefone);
        return existente;
    }

    @Override
    protected void validarExclusao(Cliente c) throws ValidacaoException {
        if (servico.clienteTemAgendamentos(c)) {
            throw new ValidacaoException("Este cliente possui agendamentos. Exclua os agendamentos antes.");
        }
    }
}
