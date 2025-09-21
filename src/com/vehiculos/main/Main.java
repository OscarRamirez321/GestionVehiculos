package com.vehiculos.main;

import com.vehiculos.modelo.*;

`
public class Main {

    public static void main(String[] args) {
        Vehiculo[] misVehiculos = new Vehiculo[3];
        misVehiculos[0] = new Carro("Toyota", "Corolla");
        misVehiculos[1] = new Moto("Honda", "CBR500R");
        misVehiculos[2] = new Camion("Volvo", "FH16");

        System.out.println("--- Demostración de Polimorfismo con el método mover() ---");

        for (Vehiculo v : misVehiculos) {
            v.mover();
        }

        System.out.println("\n--- Demostración de uso de Interfaz y casting ---");

        for (Vehiculo v : misVehiculos) {
            if (v instanceof Combustible) {
                System.out.print("[" + v.getMarca() + "] es compatible con Combustible. -> ");
                Combustible combustible = (Combustible) v;
                combustible.recargar();
            } else {
                System.out.println("[" + v.getMarca() + "] no necesita recargar combustible de esta forma.");
            }
        }
    }
}