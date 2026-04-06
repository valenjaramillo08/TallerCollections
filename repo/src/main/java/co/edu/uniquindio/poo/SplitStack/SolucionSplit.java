package co.edu.uniquindio.poo.SplitStack;

import java.util.Stack;

public class SolucionSplit {

    
    public static class Pair<A, B> {
        public final A first;
        public final B second;

        public Pair(A first, B second) {
            this.first = first;
            this.second = second;
        }

        @Override
        public String toString() {
            return "(" + first + ", " + second + ")";
        }
    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        
        for (int k = 1; k <= 5; k++) s.push(k * 10);

        System.out.println("Pila original: " + s);
        int puntoDeCorte = 2; 
        
        System.out.println("Dividiendo en la posición: " + puntoDeCorte);

        Pair<Stack<Integer>, Stack<Integer>> resultado = splitStack(s, puntoDeCorte);

        System.out.println("Subpila 1 (Fondo hasta " + puntoDeCorte + "): " + resultado.first);
        System.out.println("Subpila 2 (Desde " + puntoDeCorte + " al Tope): " + resultado.second);
    }

    public static Pair<Stack<Integer>, Stack<Integer>> splitStack(Stack<Integer> s, int i) {
        Stack<Integer> auxiliary = new Stack<>();
        Stack<Integer> p1_temp = new Stack<>();
        Stack<Integer> p2_temp = new Stack<>();
        
        Stack<Integer> subPila1 = new Stack<>();
        Stack<Integer> subPila2 = new Stack<>();

       
        while (!s.isEmpty()) {
            auxiliary.push(s.pop());
        }

        int currentIndex = 0;
     
        while (!auxiliary.isEmpty()) {
            int element = auxiliary.pop();
            if (currentIndex < i) {
                p1_temp.push(element);
            } else {
                p2_temp.push(element);
            }
            currentIndex++;
        }

     
        
        while (!p1_temp.isEmpty()) subPila1.insertElementAt(p1_temp.pop(), 0);
        while (!p2_temp.isEmpty()) subPila2.insertElementAt(p2_temp.pop(), 0);

        return new Pair<>(subPila1, subPila2);
    }
}