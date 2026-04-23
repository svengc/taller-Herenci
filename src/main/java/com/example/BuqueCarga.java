package com.example;

public class BuqueCarga extends Transporte {
    private int cantidadContenedores;

    public BuqueCarga(String IdTransporte, double combustible, double capacidadCarga, int cantidadContenedores) {
        super(IdTransporte, combustible, capacidadCarga);
        this.cantidadContenedores = cantidadContenedores;
    }
    public void atracarEnPuerto(){
        System.out.println("El buque de carga " + getIdTransporte() + " ha quedado lista la carga.");
    }
    public void mostrarDatos(){
        System.out.println("ID del Buque de Carga: " + getIdTransporte());
        System.out.println("Nivel de Combustible: " + getCombustible() + "%");
        System.out.println("Capacidad de Carga: " + getCapacidadCarga() + " toneladas");
        System.out.println("Cantidad de Contenedores: " + cantidadContenedores);
    }

}