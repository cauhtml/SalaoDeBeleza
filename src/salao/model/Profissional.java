package salao.model;

/**
 * Profissional do salão. Cada especialidade define a categoria que atende
 * e a sua própria regra de comissão (polimorfismo).
 */
public abstract class Profissional extends Pessoa {

    protected Profissional(String nome, String telefone, String cpf) {
        super(nome, telefone, cpf);
    }

    @Override
    public String getTipo() {
        return "Profissional";
    }

    public abstract String getEspecialidade();

    public abstract Categoria getCategoria();

    /** Valor que o profissional recebe por um serviço de determinado preço. */
    public abstract double calcularComissao(double valorServico);

    public abstract String getDescricaoComissao();
}
