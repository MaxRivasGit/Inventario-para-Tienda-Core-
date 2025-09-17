package com.clases;

public class ComputadoraPortatil extends ProductoElectrodomestico {
    private String memoriaRam;
    private String almacenamiento;
    private String procesador; 
    private String marca;
    private Boolean targetaDeVideo;
    private int numeroSerie;

    public ComputadoraPortatil(String nombre, double precio, int cantidadDisponible, String memoriaRam, String almacenamiento, String procesador, String marca, Boolean targetaDeVideo, int numeroSerie) {
        super(nombre, precio, cantidadDisponible);
        this.memoriaRam = memoriaRam;
        this.almacenamiento = almacenamiento;
        this.procesador = procesador;
        this.marca = marca;
        this.targetaDeVideo = targetaDeVideo;
        this.numeroSerie = numeroSerie;
    }

    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Memoria RAM: " + memoriaRam);
        System.out.println("Almacenamiento: " + almacenamiento);
        System.out.println("Procesador: " + procesador);
        System.out.println("Marca: " + marca);
        System.out.println("¿Tiene Tarjeta de Video?: " + (targetaDeVideo ? "Sí" : "No"));
        System.out.println("Número de Serie: " + numeroSerie);
    }
}
