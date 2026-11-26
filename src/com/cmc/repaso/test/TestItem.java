
package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Item;

public class TestItem {

    public static void main(String[] args) {

        // Primer producto
        Item producto1 = new Item();

        producto1.nombre = "Laptop";
        producto1.productosActuales = 20;

        System.out.println("===== PRODUCTO 1 =====");

        producto1.imprimir();

        producto1.vender(5);

        System.out.println("\n===== DESPUES DE VENDER =====");

        producto1.imprimir();

        producto1.devolver(2);

        System.out.println("\n===== DESPUES DE DEVOLVER =====");

        producto1.imprimir();


        // Segundo producto
        Item producto2 = new Item();

        producto2.nombre = "Mouse";
        producto2.productosActuales = 20;

        System.out.println("\n===== PRODUCTO 2 =====");

        producto2.imprimir();

        producto2.vender(8);

        System.out.println("\n===== DESPUES DE VENDER =====");

        producto2.imprimir();

        producto2.devolver(3);

        System.out.println("\n===== DESPUES DE DEVOLVER =====");

        producto2.imprimir();

    }

}
