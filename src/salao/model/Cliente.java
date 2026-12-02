package salao.model;

public class Cliente extends Pessoa {

    public Cliente(String nome, String telefone, String cpf) {
        super(nome, telefone, cpf);
    }

    @Override
    public String getTipo() {
        return "Cliente";
    }
}
