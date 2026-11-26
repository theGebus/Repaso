package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Validacion;

public class TestValidacion {

	public static void main(String[] args) {
		
		Validacion objeto = new Validacion();

        System.out.println("Monto 100: " + objeto.validarMonto(100));
        System.out.println("Monto 0: " + objeto.validarMonto(0));
        System.out.println("Monto -50: " + objeto.validarMonto(-50));
	}

}
