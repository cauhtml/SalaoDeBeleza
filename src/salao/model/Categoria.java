package salao.model;

/** Área de atuação de um serviço (e do profissional que pode realizá-lo). */
public enum Categoria {
    CABELO("Cabelo"),
    UNHAS("Unhas"),
    ESTETICA("Estética");

    private final String rotulo;

    Categoria(String rotulo) {
        this.rotulo = rotulo;
    }

    @Override
    public String toString() {
        return rotulo;
    }
}
