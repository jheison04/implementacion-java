package com.example;

public class Main {

    public static void main(String[] args) {

        // Producto usando constructor por defecto
        Product p1 = new Product();

        p1.setId("1");
        p1.setName("Laptop");
        p1.setPrice(1200);
        p1.setStock(5);

        // Producto usando constructor parametrizado
        Product p2 = new Product("2", "Mouse", 50, 20);

        // Mostrar información
        System.out.println(p1.toString());
        System.out.println(p2.toString());

        // Modificar datos
        p2.setPrice(45);
        p2.setStock(25);

        System.out.println("Producto actualizado:");
        System.out.println(p2.toString());
    }
}
