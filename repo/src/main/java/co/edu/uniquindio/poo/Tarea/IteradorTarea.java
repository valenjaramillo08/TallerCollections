package co.edu.uniquindio.poo.Tarea;

import java.util.Iterator;
import java.util.List;

public class IteradorTarea<T extends Tarea<?>> implements Iterator<T> {
    private List<T> lista;
    private int indice = 0;

    public IteradorTarea(List<T> lista) {
        this.lista = lista;
    }

    @Override
    public boolean hasNext() {
        return indice < lista.size();
    }

    @Override
    public T next() {
        return lista.get(indice++);
    }
}
