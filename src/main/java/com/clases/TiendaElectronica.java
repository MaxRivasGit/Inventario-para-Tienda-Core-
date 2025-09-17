package com.clases;

import java.util.ArrayList;

public class TiendaElectronica {
    private ArrayList<ProductoElectrodomestico> listaDeProductos = new ArrayList<>();

    public void agregarProducto(ProductoElectrodomestico nombreProducto) {
        listaDeProductos.add(nombreProducto);
    }

    public void mostrarInventario() {
        if (listaDeProductos.isEmpty()) {
            System.out.println("Fuera de Stock.");
            return;
        }
        for (ProductoElectrodomestico producto : listaDeProductos) {
            producto.mostrarInformacion();
            System.out.println("-----------------------");
        }
    }

    public ProductoElectrodomestico buscarProducto (String nombre) {
        for (ProductoElectrodomestico producto :listaDeProductos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }
        return null;
    }

    public boolean venderProducto(String nombre, int cantidad) {
    ProductoElectrodomestico producto = buscarProducto(nombre);

    if (producto == null) {
        System.out.println("Producto no encontrado.");
        return false;

    } else if (producto.getCantidadDisponible() < cantidad) {
        System.out.println(nombre + " agotado.");
        return false;

    } else { 
        producto.setCantidadDisponible(producto.getCantidadDisponible() - cantidad);
        System.out.println("Venta exitosa de " + cantidad + " unidad(es) de " + nombre + ".");
        return true;
    }
}
}
