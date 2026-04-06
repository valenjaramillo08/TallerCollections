package co.edu.uniquindio.poo;

import java.util.Iterator;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        Repositorio<String> repo = new Repositorio<>();

        repo.agregar("hola");
        repo.agregar("chao");
        repo.agregar("clase");

        Iterator<String> iterador = repo.iterator();

        while( iterador.hasNext()){

            String palabra = iterador.next();
        
            System.out.println("numero: " + palabra );
        }
       

    
    }
}
