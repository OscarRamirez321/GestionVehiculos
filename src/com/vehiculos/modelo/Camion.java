package com.vehiculos.modelo;


public class Camion extends Vehiculo implements Combustible {


    public Camion(String marca, String modelo) {
        // Llama al constructor de la clase padre (Vehiculo).
        super(marca, modelo);
    }


    @Override
    public void mover() {
        System.out.println("El camión " + marca + " " + modelo + " transporta su carga por la autopista.");
    }


    @Override
    public void recargar() {
        System.out.println("El camión " + marca + " está recargando diésel para su largo viaje.");
    }
}