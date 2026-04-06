package co.edu.uniquindio.poo.Comparator;

public class Comparar<T extends Comparable> implements Comparator<T>  {




    @Override
    public int comparar(T d1, T  d2){

        if( d1 == null || d2 == null ){
            throw new IllegalArgumentException("Los objetos no pueden ser nulos");
        }

        return d1.compareTo(d2);
        }

        
    
}

    
