package co.edu.uniquindio.poo.Tarea;

import java.time.LocalDate;
import java.util.Iterator;

public class Tarea<T> implements Iterable<T> {

    public String descripcion;
    public T prioridad;
    public LocalDate fechaVencimiento;
    

    public Tarea(String descripcion, T prioridad, LocalDate fechaVencimiento){
        this.descripcion= descripcion;
        this.prioridad= prioridad;
        this.fechaVencimiento= fechaVencimiento;
    }


    public String getDescripcion() {
        return descripcion;
    }


    public T getPrioridad() {
        return prioridad;
    }


    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }


    @Override
    public String toString() {
        return "Tarea [descripcion=" + descripcion + ", prioridad=" + prioridad + ", fechaVencimiento="
                + fechaVencimiento + "]";
    }


    @Override
    public Iterator<T> iterator() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'iterator'");
    }


   
    

    
    
}
