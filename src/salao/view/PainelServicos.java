package salao.view;

import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JTextField;
import salao.exception.ValidacaoException;
import salao.model.Categoria;
import salao.model.Servico;
import salao.service.SalaoService;
import salao.util.Validador;

public class PainelServicos extends PainelCrud<Servico> {
    private final SalaoService servico;
    private JTextField txtNome;
    private JComboBox<Categoria> cmbCategoria;
    private JTextField txtPreco;
    private JTextField txtDuracao;

    public PainelServicos(SalaoService servico) {
        super(servico.getServicos(), new String[]{"Serviço", "Categoria", "Preço", "Duração (min)"});
        this.servico = servico;
    }

    @Override
    protected Object[] linha(Servico s) {
        return new Object[]{s.getNome(), s.getCategoria(), Validador.moeda(s.getPreco()), s.getDuracaoMinutos()};
    }

    @Override
    protected JPanel criarFormulario(Servico s) {
        txtNome = new JTextField(s == null ? "" : s.getNome(), 20);
        cmbCategoria = new JComboBox<>(Categoria.values());
        txtPreco = new JTextField(s == null ? "" : String.format("%.2f", s.getPreco()).replace('.', ','));
        txtDuracao = new JTextField(s == null ? "" : String.valueOf(s.getDuracaoMinutos()));
        if (s != null) {
            cmbCategoria.setSelectedItem(s.getCategoria());
        }
        return formulario(new String[]{"Nome:", "Categoria:", "Preço (R$):", "Duração (minutos):"},
                new JComponent[]{txtNome, cmbCategoria, txtPreco, txtDuracao});
    }

    @Override
    protected Servico lerFormulario(Servico existente) throws ValidacaoException {
        String nome = Validador.texto(txtNome.getText(), "Nome");
        Categoria categoria = (Categoria) cmbCategoria.getSelectedItem();
        double preco = Validador.preco(txtPreco.getText());
        int duracao = Validador.minutos(txtDuracao.getText());
        if (existente == null) {
            return new Servico(nome, categoria, preco, duracao);
        }
        existente.setNome(nome);
        existente.setCategoria(categoria);
        existente.setPreco(preco);
        existente.setDuracaoMinutos(duracao);
        return existente;
    }

    @Override
    protected void validarExclusao(Servico s) throws ValidacaoException {
        if (servico.servicoTemAgendamentos(s)) {
            throw new ValidacaoException("Este serviço possui agendamentos. Exclua os agendamentos antes.");
        }
    }
}
