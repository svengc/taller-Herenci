package com.example;
    
public class CamionDeReparto extends Transporte {
    private boolean tieneRefrigeracion;

    public CamionDeReparto(String IdTransporte, double combustible, double capacidadCarga, boolean tieneRefrigeracion) {
        super(IdTransporte, combustible, capacidadCarga);
        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    @Override
    public void viajar(int distancia) {
        double consumo;
        if (tieneRefrigeracion) {
            consumo = (distancia / 10.0) * 0.2; // Consumo adicional del 20% por refrigeración
        } else {
            consumo = distancia / 10.0;
        }
        double nuevoCombustible = getCombustible() - consumo;
        setCombustible(nuevoCombustible);
    }
}
