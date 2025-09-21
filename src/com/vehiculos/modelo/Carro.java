package com.vehiculos.modelo;


public class Carro extends Vehiculo implements Combustible {


    public Carro(String marca, String modelo) {
        // Llama al constructor de la clase padre (Vehiculo).
        super(marca, modelo);
    }


    @Override
    public void mover() {
        System.out.println("El carro " + marca + " " + modelo + " está rodando por la carretera.");
    }


    @Override
    public void recargar() {
        System.out.println("El carro " + marca + " está recargando gasolina en la estación de servicio.");
    }
}