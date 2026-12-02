package salao.repository;

import java.util.List;

/** Contrato de armazenamento (CRUD) para qualquer entidade do sistema. */
public interface Repositorio<T> {
    void adicionar(T item);

    List<T> listar();

    void atualizar(int indice, T item);

    void remover(int indice);
}
