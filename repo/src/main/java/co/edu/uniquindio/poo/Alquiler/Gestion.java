package co.edu.uniquindio.poo.Alquiler;

import java.util.List;

public class Gestion {

    public void alquilarVehiculos(List<? extends Vehiculo> lista){

        for(Vehiculo a : lista){
            a.alquilar();
        }
        
    }
    
}
