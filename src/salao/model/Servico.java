package salao.model;

public class Servico {
    private String nome;
    private Categoria categoria;
    private double preco;
    private int duracaoMinutos;

    public Servico(String nome, Categoria categoria, double preco, int duracaoMinutos) {
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.duracaoMinutos = duracaoMinutos;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public int getDuracaoMinutos() { return duracaoMinutos; }
    public void setDuracaoMinutos(int duracaoMinutos) { this.duracaoMinutos = duracaoMinutos; }

    @Override
    public String toString() {
        return nome;
    }
}
