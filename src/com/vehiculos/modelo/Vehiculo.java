package com.vehiculos.modelo;


public abstract class Vehiculo {

    // Atributos protegidos para que sean accesibles por las clases hijas.
    protected String marca;
    protected String modelo;


    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }


    public abstract void mover();


    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }
}