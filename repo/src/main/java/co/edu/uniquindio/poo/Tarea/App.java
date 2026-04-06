package co.edu.uniquindio.poo.Tarea;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Iterator;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
    


    ListaDeTareas<Tarea<String>> listaTareas = new ListaDeTareas<>();
    listaTareas.agregar(new Tarea<String>("tarea programacion", "Alta", LocalDate.of(2026, 6, 6)));
    listaTareas.agregar(new Tarea<String>("tarea calculo","Media" , LocalDate.of(2026, 02, 2)));
    listaTareas.agregar(new Tarea<String>("hola", "baja", LocalDate.of(2026, 01, 01)));

    System.out.println(listaTareas.tareaPorPrioridad());

    Iterator<Tarea<String>> it = listaTareas.iterator();

        while (it.hasNext()) {
            Tarea<String> tareaActual = it.next();
            System.out.println("Tarea: " + tareaActual.getDescripcion() + " Prioridad: " + tareaActual.getPrioridad() + "fecha: " + tareaActual.getFechaVencimiento());
        }

    listaTareas.tareasVencimiento();

}
}
