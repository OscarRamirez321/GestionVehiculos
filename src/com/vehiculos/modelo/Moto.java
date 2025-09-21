package com.vehiculos.modelo;


public class Moto extends Vehiculo {


    public Moto(String marca, String modelo) {
        // Llama al constructor de la clase padre (Vehiculo).
        super(marca, modelo);
    }


    @Override
    public void mover() {
        System.out.println("La moto " + marca + " " + modelo + " avanza ágilmente entre el tráfico.");
    }
}