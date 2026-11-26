
package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Producto;

public class TestProducto {

    public static void main(String[] args) {

        Producto producto1 = new Producto("Laptop", 1000);

        producto1.setPrecio(-800);

        System.out.println("Producto: " + producto1.nombre);
        System.out.println("Precio: " + producto1.precio);

        System.out.println("Precio promocional: "
                + producto1.calcularPrecioPromo(20));

    }

}
