package salao.model;

public class Esteticista extends Profissional {
    private static final double PERCENTUAL = 0.30;
    private static final double BONUS_FIXO = 5.0;

    public Esteticista(String nome, String telefone, String cpf) {
        super(nome, telefone, cpf);
    }

    @Override
    public String getEspecialidade() { return "Esteticista"; }

    @Override
    public Categoria getCategoria() { return Categoria.ESTETICA; }

    @Override
    public double calcularComissao(double valorServico) {
        return valorServico * PERCENTUAL + BONUS_FIXO;
    }

    @Override
    public String getDescricaoComissao() { return "30% + R$ 5,00 fixos"; }
}
