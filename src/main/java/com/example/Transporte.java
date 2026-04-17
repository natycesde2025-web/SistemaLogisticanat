package com.example;

public class Transporte {

    private String idTransporte;
    private double combustible;
    private double capacidadCarga;

    public Transporte(String idTransporte, double combustible, double capacidadCarga) {
        this.idTransporte = idTransporte;
        setCombustible(combustible);
        setCapacidadCarga(capacidadCarga);
    }

    public String getIdTransporte() { return idTransporte; }
    public double getCombustible() { return combustible; }
    public double getCapacidadCarga() { return capacidadCarga; }

    public void setCombustible(double nivel) {
        if (nivel < 0) {
            this.combustible = 0;
        } else if (nivel > 100) {
            this.combustible = 100;
        } else {
            this.combustible = nivel;
        }
    }

    public void setCapacidadCarga(double carga) {
        if (carga < 0) {
            System.out.println("Error: la capacidad de carga no puede ser negativa.");
        } else {
            this.capacidadCarga = carga;
        }
    }

    public void viajar(int distancia) {
        combustible = combustible - (distancia / 10.0);
        System.out.println(idTransporte + " viajó " + distancia + "km. Combustible restante: " + combustible);
    }
}
