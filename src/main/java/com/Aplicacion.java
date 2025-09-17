package com;

import com.clases.ComputadoraPortatil;
import com.clases.ProductoElectrodomestico;
import com.clases.Televisor;
import com.clases.TiendaElectronica;

public class Aplicacion {
    public static void main(String[] args) {
        Televisor tv1 = new Televisor("Samsung QLED", 550000, 10, "4K", true, "55 pulgadas", "Samsung");
        Televisor tv2 = new Televisor("LG OLED", 750000, 5, "4K", true, "65 pulgadas", "LG");
        Televisor tv3 = new Televisor("Sony Bravia", 600000, 8, "4K", true, "50 pulgadas", "Sony");

        ComputadoraPortatil laptop1 = new ComputadoraPortatil("Dell XPS 13", 1200000, 7, "16GB", "512GB SSD", "Intel i7", "Dell", true, 123456);
        ComputadoraPortatil laptop2 = new ComputadoraPortatil("MacBook Pro", 2000000, 4, "16GB", "1TB SSD", "Apple M1", "Apple", true, 654321);
        ComputadoraPortatil laptop3 = new ComputadoraPortatil("HP Spectre x360", 1300000, 6, "32GB", "512GB SSD", "Intel i7", "HP", true, 789012);

        ProductoElectrodomestico electro1 = new ProductoElectrodomestico("Aspiradora Dyson", 300000, 15);
        ProductoElectrodomestico electro2 = new ProductoElectrodomestico("Microondas Panasonic", 200000, 12);
        ProductoElectrodomestico electro3 = new ProductoElectrodomestico("Refrigerador LG", 1500000, 3);

        TiendaElectronica tienda = new TiendaElectronica();
        tienda.agregarProducto(tv1);
        tienda.agregarProducto(tv2);
        tienda.agregarProducto(tv3);
        tienda.agregarProducto(laptop1);
        tienda.agregarProducto(laptop2);
        tienda.agregarProducto(laptop3);
        tienda.agregarProducto(electro1);
        tienda.agregarProducto(electro2);
        tienda.agregarProducto(electro3);
        tienda.mostrarInventario();
        tienda.venderProducto("LG OLED", 2);
        tienda.venderProducto("MacBook Pro", 1);
        tienda.venderProducto("Aspiradora Dyson", 5);
        tienda.mostrarInventario();
    }
}