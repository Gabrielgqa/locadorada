package repository;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Repositorio<T> {
    private final List<T> dados = new ArrayList<>();

    public void adicionar(T item) {
        dados.add(item);
    }

    public T buscar(Predicate<T> condicao) {
        for (T item : dados) {
            if (condicao.test(item)) {
                return item;
            }
        }
        return null;
    }

    public List<T> buscarTodos(Predicate<T> condicao) {
        List<T> encontrados = new ArrayList<>();
        for (T item : dados) {
            if (condicao.test(item)) {
                encontrados.add(item);
            }
        }
        return encontrados;
    }
}
