package salao.model;

/** Classe abstrata base para quem é cadastrado no salão (clientes e profissionais). */
public abstract class Pessoa {
    private String nome;
    private String telefone;
    private String cpf;

    protected Pessoa(String nome, String telefone, String cpf) {
        this.nome = nome;
        this.telefone = telefone;
        this.cpf = cpf;
    }

    public abstract String getTipo();

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    @Override
    public String toString() {
        return nome;
    }
}
