package salao.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import salao.exception.ValidacaoException;
import salao.repository.Repositorio;

/**
 * Painel genérico de CRUD (tabela + botões Novo, Editar e Excluir).
 * Cada tela concreta só informa as colunas, o formulário e como ler os dados.
 */
public abstract class PainelCrud<T> extends JPanel {
    protected final Repositorio<T> repositorio;
    private final DefaultTableModel modelo;
    private final JTable tabela;

    protected PainelCrud(Repositorio<T> repositorio, String[] colunas) {
        this.repositorio = repositorio;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        modelo = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };
        tabela = new JTable(modelo);
        tabela.setRowHeight(24);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        JButton btnNovo = new JButton("Novo");
        JButton btnEditar = new JButton("Editar");
        JButton btnExcluir = new JButton("Excluir");
        btnNovo.addActionListener(e -> salvar(null, -1));
        btnEditar.addActionListener(e -> editar());
        btnExcluir.addActionListener(e -> excluir());

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        botoes.add(btnNovo);
        botoes.add(btnEditar);
        botoes.add(btnExcluir);
        add(botoes, BorderLayout.NORTH);
    }

    /** Valores de uma linha da tabela para o item. */
    protected abstract Object[] linha(T item);

    /** Monta o formulário (preenchido com os dados do item, se for edição). */
    protected abstract JPanel criarFormulario(T existente);

    /**
     * Lê e valida o formulário. Se "existente" for nulo, devolve um novo objeto;
     * senão, atualiza e devolve o próprio objeto existente.
     */
    protected abstract T lerFormulario(T existente) throws ValidacaoException;

    /** Permite bloquear a exclusão (por exemplo, item usado em agendamentos). */
    protected void validarExclusao(T item) throws ValidacaoException { }

    protected JPanel formulario(String[] rotulos, JComponent[] campos) {
        JPanel painel = new JPanel(new GridLayout(0, 2, 8, 8));
        for (int i = 0; i < rotulos.length; i++) {
            painel.add(new JLabel(rotulos[i]));
            painel.add(campos[i]);
        }
        return painel;
    }

    public void atualizar() {
        modelo.setRowCount(0);
        for (T item : repositorio.listar()) {
            modelo.addRow(linha(item));
        }
    }

    private int linhaSelecionada() {
        int indice = tabela.getSelectedRow();
        if (indice < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um registro na tabela.",
                    "Atenção", JOptionPane.INFORMATION_MESSAGE);
        }
        return indice;
    }

    private void editar() {
        int indice = linhaSelecionada();
        if (indice >= 0) {
            salvar(repositorio.listar().get(indice), indice);
        }
    }

    private void salvar(T existente, int indice) {
        JPanel form = criarFormulario(existente);
        String titulo = existente == null ? "Novo cadastro" : "Editar cadastro";
        while (true) {
            int opcao = JOptionPane.showConfirmDialog(this, form, titulo,
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (opcao != JOptionPane.OK_OPTION) {
                return;
            }
            try {
                T item = lerFormulario(existente);
                if (existente == null) {
                    repositorio.adicionar(item);
                } else {
                    repositorio.atualizar(indice, item);
                }
                atualizar();
                return;
            } catch (ValidacaoException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Dados inválidos", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void excluir() {
        int indice = linhaSelecionada();
        if (indice < 0) {
            return;
        }
        int resposta = JOptionPane.showConfirmDialog(this, "Deseja realmente excluir este registro?",
                "Confirmar exclusão", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            validarExclusao(repositorio.listar().get(indice));
            repositorio.remover(indice);
            atualizar();
        } catch (ValidacaoException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Não foi possível excluir", JOptionPane.WARNING_MESSAGE);
        }
    }
}
