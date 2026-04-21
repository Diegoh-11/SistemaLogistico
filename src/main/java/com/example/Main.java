package com.example;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // 1. Instanciación Segura
        CamionDeReparto camion = new CamionDeReparto("CAMION-01", 100, 5000, true);
        BuqueCarga buque = new BuqueCarga("BUQUE-01", 100, 20000, 50);

        // 2. Prueba de Fuego (Validación del Setter)
        System.out.println("=== Prueba de Fuego ===");
        camion.setCombustible(-30);
        System.out.println("Combustible tras setCombustible(-30): " + camion.getCombustible()); // Debe ser 0

        // Restaurar combustible para la demo
        camion.setCombustible(100);

        // 3. Demostración de Polimorfismo
        System.out.println("\n=== Demostración de Polimorfismo ===");
        ArrayList<Transporte> flota = new ArrayList<>();
        flota.add(camion);
        flota.add(buque);

        for (Transporte t : flota) {
            t.viajar(100);
        }
        // El camión consume 20 unidades (refrigeración activa), el buque consume 10 unidades
    }
}
