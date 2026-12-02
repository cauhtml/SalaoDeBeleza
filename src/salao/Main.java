package salao;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import salao.service.SalaoService;
import salao.view.TelaPrincipal;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // se falhar, segue com o visual padrão do Swing
        }
        SalaoService servico = new SalaoService();
        servico.carregarExemplos(); // remova esta linha para começar com o sistema vazio
        SwingUtilities.invokeLater(() -> new TelaPrincipal(servico).setVisible(true));
    }
}
