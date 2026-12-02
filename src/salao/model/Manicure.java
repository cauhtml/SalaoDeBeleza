package salao.model;

public class Manicure extends Profissional {
    private static final double PERCENTUAL = 0.50;

    public Manicure(String nome, String telefone, String cpf) {
        super(nome, telefone, cpf);
    }

    @Override
    public String getEspecialidade() { return "Manicure"; }

    @Override
    public Categoria getCategoria() { return Categoria.UNHAS; }

    @Override
    public double calcularComissao(double valorServico) {
        return valorServico * PERCENTUAL;
    }

    @Override
    public String getDescricaoComissao() { return "50% do serviço"; }
}
