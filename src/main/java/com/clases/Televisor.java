package com.clases;

public class Televisor extends ProductoElectrodomestico {
    private String resolucion;
    private boolean esSmartTV;
    private String tamanioPantalla;
    private String marca;

    public Televisor(String nombre, double precio, int cantidadDisponible, String resolucion, boolean esSmartTV, String tamanioPantalla, String marca) {
        super(nombre, precio, cantidadDisponible);
        this.resolucion = resolucion;
        this.esSmartTV = esSmartTV;
        this.tamanioPantalla = tamanioPantalla;
        this.marca = marca;
    }

    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Resolución de Pantalla: " + resolucion);
        System.out.println("¿Es Smart TV?: " + (esSmartTV ? "Sí" : "No"));
        System.out.println("Tamaño de Pantalla: " + tamanioPantalla);
        System.out.println("Marca: " + marca);
    }
}
