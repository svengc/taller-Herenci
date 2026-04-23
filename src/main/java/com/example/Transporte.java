package com.example;

public class Transporte {
    private String IdTransporte;
    protected double combustible;
    private double capacidadCarga;

    public Transporte(String IdTransporte, double combustible, double capacidadCarga) {
        this.IdTransporte = IdTransporte;
        setCombustible(combustible);
        this.capacidadCarga = capacidadCarga;
    }

    public String getIdTransporte() {
        return IdTransporte;
    }

    public void setIdTransporte(String idTransporte) {
        IdTransporte = idTransporte;
    }

    public double getCombustible() {
        return combustible;
    }

    public void setCombustible(double nivel) {
        if (nivel < 0) {
            this.combustible = 0;
        } else if (nivel > 100) {
            this.combustible = 100;

        } else {
            this.combustible = nivel;
        }
    }

    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(double carga) {
        if (carga < 0) {
            System.out.println("Error: La capacidad de carga no puede ser negativa.");
        } else {
            this.capacidadCarga = carga;
        }
    }

    public void viajar(int distancia) {
        double consumo = distancia / 10.0;
        double nuevoCombustible = getCombustible() - consumo;
        setCombustible(nuevoCombustible);
    }
}