package co.edu.uniquindio.poo.Tarea;

import java.util.ArrayList;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class ListaDeTareas<T extends Tarea> implements Iterable<T>  {

    private List<T> listaTareas = new ArrayList<>();


    public void agregar(T t) {
        listaTareas.add(t);
    }


    public List<T> tareaPorPrioridad(){
    
        List<T> listaNueva = new ArrayList<>();
        for(T t : listaTareas){
            if(t.getPrioridad().equals("Alta")){
                listaNueva.add(t);
            }

        };

        return listaNueva;
    }

    public void tareasVencimiento(){

        List<T> listaOrdenadaVencimiento = new ArrayList<>(listaTareas);

        listaOrdenadaVencimiento.sort(Comparator.comparing(t -> t.getFechaVencimiento()));
        System.out.println("tareas por vencimiento:");
        for(T tarea: listaOrdenadaVencimiento){
            System.out.println(tarea);
        }
    }

    @Override
    public Iterator<T> iterator() {

        return new IteradorTarea<>(listaTareas);
    }


  



    
    
    



    
}
