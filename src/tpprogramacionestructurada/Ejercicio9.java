/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpprogramacionestructurada;

import java.util.Scanner;

/**
 *
 * @author gonza
 */
public class Ejercicio9 {
    
    // a) Calcular el costo de envío
    public static double calcularCostoEnvio(double peso, String zona) {
        if (zona.equalsIgnoreCase("Nacional")) {
            return peso * 5;
        } else if (zona.equalsIgnoreCase("Internacional")) {
            return peso * 10;
        } else {
            return -1; // zona inválida
        }
    }

    // b) Calcular el total de la compra
    public static double calcularTotalCompra(double precioProducto, double costoEnvio) {
        return precioProducto + costoEnvio;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double precioProducto, peso, costoEnvio, total;
        String zona;

        System.out.print("Ingrese el precio del producto: ");
        precioProducto = entrada.nextDouble();

        System.out.print("Ingrese el peso del paquete en kg: ");
        peso = entrada.nextDouble();

        entrada.nextLine(); // limpiar buffer

        System.out.print("Ingrese la zona de envio (Nacional/Internacional): ");
        zona = entrada.nextLine();

        costoEnvio = calcularCostoEnvio(peso, zona);

        if (costoEnvio == -1) {
            System.out.println("Zona de envio invalida. Intente nuevamente.");
        } else {
            total = calcularTotalCompra(precioProducto, costoEnvio);

            System.out.println("\nEl costo de envio es: " + costoEnvio);
            System.out.println("El total a pagar es: " + total);
        }
    }
}
