package com.example;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // 1. INSTANCIACIÓN SEGURA
        System.out.println("=== Creando vehículos ===");
        CamionDeReparto camion = new CamionDeReparto("CAM-01", 100, 5000, true);
        BuqueCarga buque = new BuqueCarga("BUQ-01", 100, 50000, 50);

        // 2. PRUEBA DE FUEGO (Validación del setter)
        System.out.println("\n=== Prueba de Validación ===");
        camion.setCombustible(-20);
        System.out.println("Combustible del camión tras setCombustible(-20): " + camion.getCombustible());

        // 3. DEMOSTRACIÓN DE POLIMORFISMO
        System.out.println("\n=== Polimorfismo: ambos viajan 100km ===");
        ArrayList<Transporte> flota = new ArrayList<>();
        flota.add(camion);
        flota.add(buque);

        for (Transporte t : flota) {
            t.viajar(100);
        }

        // 4. MÉTODOS PROPIOS DEL BUQUE
        System.out.println("\n=== Métodos propios del Buque ===");
        buque.atracarEnPuerto();
        buque.mostrarDatos();
    }
}
