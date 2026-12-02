package salao.view;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import salao.service.SalaoService;

public class TelaPrincipal extends JFrame {

    public TelaPrincipal(SalaoService servico) {
        super("Salão de Beleza - Gerenciamento");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 520);
        setLocationRelativeTo(null);

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Agendamentos", new PainelAgendamentos(servico));
        abas.addTab("Clientes", new PainelClientes(servico));
        abas.addTab("Profissionais", new PainelProfissionais(servico));
        abas.addTab("Serviços", new PainelServicos(servico));

        // Atualiza a tabela sempre que a aba é aberta (e já na primeira)
        abas.addChangeListener(e -> ((PainelCrud<?>) abas.getSelectedComponent()).atualizar());
        ((PainelCrud<?>) abas.getSelectedComponent()).atualizar();

        add(abas);
    }
}
