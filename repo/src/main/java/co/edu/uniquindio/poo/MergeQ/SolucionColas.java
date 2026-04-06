package co.edu.uniquindio.poo.MergeQ;

import java.util.LinkedList;
import java.util.Queue;

public class SolucionColas {

    public static void main(String[] args) {
        
        Queue<Integer> cola1 = new LinkedList<>();
        cola1.add(1);
        cola1.add(3);
        cola1.add(5);

        
        Queue<Integer> cola2 = new LinkedList<>();
        cola2.add(2);
        cola2.add(4);
        cola2.add(6);

        System.out.println("Cola 1: " + cola1);
        System.out.println("Cola 2: " + cola2);

       
        Queue<Integer> resultado = mergeQueues(cola1, cola2);

        System.out.println("Cola Intercalada: " + resultado);
    }

    
    
    public static <T> Queue<T> mergeQueues(Queue<T> cola1, Queue<T> cola2) {
        Queue<T> result = new LinkedList<>();

      
        while (!cola1.isEmpty() || !cola2.isEmpty()) {
         
            if (!cola1.isEmpty()) {
                result.add(cola1.poll());
            }
            
            if (!cola2.isEmpty()) {
                result.add(cola2.poll());
            }
        }

        return result;
    }
}
