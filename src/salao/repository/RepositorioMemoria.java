package salao.repository;

import java.util.ArrayList;
import java.util.List;

/** Implementação que guarda os objetos em uma lista, em memória. */
public class RepositorioMemoria<T> implements Repositorio<T> {
    private final List<T> itens = new ArrayList<>();

    @Override
    public void adicionar(T item) {
        itens.add(item);
    }

    @Override
    public List<T> listar() {
        return new ArrayList<>(itens);
    }

    @Override
    public void atualizar(int indice, T item) {
        itens.set(indice, item);
    }

    @Override
    public void remover(int indice) {
        itens.remove(indice);
    }
}
