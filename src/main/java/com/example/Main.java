package com.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        CamionDeReparto camion = new CamionDeReparto("Camion-001", 80.0, 5000.0, true);
        BuqueCarga buque = new BuqueCarga("Buque-001", 90.0, 20000.0, 100);

        camion.setCombustible(-20);
        buque.setCombustible(-20);

        System.out.println("\n Nivel de combustible del camión: " + camion.getCombustible() + "%");
        System.out.println("\n Nivel de combustible del buque: " + buque.getCombustible() + "%");

        ArrayList<Transporte> flota = new ArrayList<>();
        flota.add(camion);
        flota.add(buque);

        for (Transporte transporte : flota) {
            transporte.viajar(100);
        }
        System.out.println("\nDespués del viaje:");
        System.out.println("Camión combustible: " + camion.getCombustible());
        System.out.println("Buque combustible: " + buque.getCombustible());

        buque.atracarEnPuerto();
        buque.mostrarDatos();
    }
}