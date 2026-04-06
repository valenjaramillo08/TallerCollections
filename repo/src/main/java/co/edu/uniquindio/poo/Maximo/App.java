package co.edu.uniquindio.poo.Maximo;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main( String [] args ){

        Maximo max = new Maximo();

        List<Integer> lista = new ArrayList<>();

        lista.add(10);
        lista.add(12);
        lista.add(20);

        System.out.println(max.maximo(lista));
        
    }
    
}
