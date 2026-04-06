package co.edu.uniquindio.poo.Maximo;

import java.util.List;

public class Maximo{
    
    


    public <T extends Comparable<T>> T maximo(List<T> lista){
        if( lista == null || lista.isEmpty()){
            return null;
        }

        T objetoPrincipal = lista.get(0);
        for( T obj: lista){
            if(obj.compareTo(objetoPrincipal) > 0){
                objetoPrincipal = obj;
            }
        }

        return objetoPrincipal;
    }
    
}
