package co.edu.uniquindio.poo;

import java.util.Iterator;
import java.util.List;

public class IteratorRepo<T> implements Iterator<T>{

    public List<T> lista;
    public int index;

    public IteratorRepo( List<T> lista){
        this.lista=lista;
        this.index= lista.size() -1;
    }
    
    @Override
    public boolean hasNext() {
       return index >=0;
        
    }

    
    @Override
    public T next() {
       if(!hasNext()){
         throw new IndexOutOfBoundsException();
       }

       T t = lista.get(index);
       index --;
       return t;
    }

    public List<T> getLista() {
        return lista;
    }
    public int getIndex() {
        return index;
    }



    
    
}
