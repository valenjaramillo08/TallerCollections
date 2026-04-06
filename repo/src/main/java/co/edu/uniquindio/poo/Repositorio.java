package co.edu.uniquindio.poo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Repositorio<T> implements Iterable<T>{

    private List<T> listaObjetos = new ArrayList<>();

    public void agregar(T elemento){
        listaObjetos.add(elemento);
    }

    public T obtener(int index){
       if (index < 0 || index >= listaObjetos.size()) {
        throw new IndexOutOfBoundsException("Índice fuera de rango");
    }

        return listaObjetos.get(index);
    }

    public void recorrerLista(){
        listaObjetos.forEach(objeto-> System.out.println(objeto));
    }

    @Override
    public Iterator<T> iterator() {
       return new IteratorRepo<>(listaObjetos);
    }


    
}
