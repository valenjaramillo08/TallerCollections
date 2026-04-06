package co.edu.uniquindio.poo.Alquiler;

import java.util.ArrayList;
import java.util.List;

public class App {

    public static void main(String[] args) {
        Gestion gestor =new Gestion();
        //Lista de motos
        List<Moto> motos = new ArrayList<>();
        motos.add(new Moto());
        motos.add(new Moto());
        motos.add(new Moto());

        //lista mixta de todo tipo de vehiculos
        List<Vehiculo>  vehiculos = new ArrayList<>();
        vehiculos.add(new Camion());
        vehiculos.add(new Auto());
        vehiculos.add(new Moto());

        gestor.alquilarVehiculos(vehiculos);
        
    }
    
}
