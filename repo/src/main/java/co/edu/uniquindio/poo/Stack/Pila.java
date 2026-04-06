package co.edu.uniquindio.poo.Stack;

import java.util.Stack;

public class Pila {

    public static void main(String[] args) {
        // Creamos la pila inicial
        Stack<Integer> miPila = new Stack<>();
        
       
        miPila.push(10); 
        miPila.push(20); 
        miPila.push(30); 
        miPila.push(40); 
        miPila.push(50); 
        miPila.push(60); 

        System.out.println("Pila inicial (Fondo a Tope): " + miPila);
        System.out.println("Extrayendo desde el índice 2 hasta el 5 (exclusivo)...");
        System.out.println("---------------------------------------------------");

       
        Stack<Integer> extraidos = spliceStack(miPila, 2, 5);

        // Resultados
        System.out.println("Pila original después del proceso: " + miPila);
        System.out.println("Nueva pila con elementos extraídos: " + extraidos);
    }

   
     
    public static Stack<Integer> spliceStack(Stack<Integer> s, int i, int j) {
        Stack<Integer> auxiliary = new Stack<>();
        Stack<Integer> result = new Stack<>();
        Stack<Integer> tempResult = new Stack<>();

       
        while (!s.isEmpty()) {
            auxiliary.push(s.pop());
        }

        int currentIndex = 0;

    
        while (!auxiliary.isEmpty()) {
            int element = auxiliary.pop();
            
            if (currentIndex >= i && currentIndex < j) {
             
                tempResult.push(element);
            } else {
               
                s.push(element);
            }
            currentIndex++;
        }

        
        while (!tempResult.isEmpty()) {
            result.push(tempResult.pop());
        }

        return result;
    }
}
