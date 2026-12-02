package salao.model;

public class Cabeleireiro extends Profissional {
    private static final double PERCENTUAL = 0.40;

    public Cabeleireiro(String nome, String telefone, String cpf) {
        super(nome, telefone, cpf);
    }

    @Override
    public String getEspecialidade() { return "Cabeleireiro(a)"; }

    @Override
    public Categoria getCategoria() { return Categoria.CABELO; }

    @Override
    public double calcularComissao(double valorServico) {
        return valorServico * PERCENTUAL;
    }

    @Override
    public String getDescricaoComissao() { return "40% do serviço"; }
}
