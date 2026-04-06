package co.edu.uniquindio.poo.PairList;

import java.util.ArrayList;
import java.util.List;

public class PairList<K, V> {

    // 1. Almacena una lista de pares genéricos
    private List<Pair<K, V>> listaDePares = new ArrayList<>();

    // 2. Método para AGREGAR
    public void agregar(K clave, V valor) {
        listaDePares.add(new Pair<>(clave, valor));
    }

    // 3. Método para ELIMINAR (por clave)
    public boolean eliminar(K clave) {
        // removeIf devuelve true si encontró y eliminó algo
        return listaDePares.removeIf(p -> p.getClave().equals(clave));
    }

    // 4. Métodos para OBTENER
    
    // Opción A: Obtener todos los pares (retorna la lista completa)
    public List<Pair<K, V>> obtenerTodos() {
        return new ArrayList<>(listaDePares); // Devolvemos una copia por seguridad
    }

    // Opción B: Obtener un valor específico por su clave
    public V obtenerValor(K clave) {
        for (Pair<K, V> p : listaDePares) {
            if (p.getClave().equals(clave)) {
                return p.getValor();
            }
        }
        return null; // Si no lo encuentra
    }


    
    @Override
    public String toString() {
        return "PairList [listaDePares=" + listaDePares +  "]";
    }



    // --- Clase interna Pair (Indispensable para que sea una "Lista de Pares") ---
   
}