package com.example;

public class BuqueCarga extends Transporte {

    private int cantidadContenedores;

    public BuqueCarga(String idTransporte, double combustible, double capacidadCarga, int cantidadContenedores) {
        super(idTransporte, combustible, capacidadCarga);
        this.cantidadContenedores = cantidadContenedores;
    }

    public int getCantidadContenedores() {
        return cantidadContenedores;
    }

    public void setCantidadContenedores(int cantidadContenedores) {
        this.cantidadContenedores = cantidadContenedores;
    }

    public void atracarBarco() {
        System.out.println("El transporte [" + getIdTransporte() + "] ha atracado y está listo para descarga.");
    }

    public void mostrarInfo() {
        System.out.println("Buque ID: " + getIdTransporte()
                + " | Combustible: " + getCombustible()
                + " | Capacidad: " + getCapacidadCarga()
                + " | Contenedores: " + cantidadContenedores);
    }
}
