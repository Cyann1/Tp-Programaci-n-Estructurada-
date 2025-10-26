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
public class Ejercicio8 {
    
    // CALCULAR EL PRECIO FINAL
    public static double calcularPrecioFinal(double precioBase, double impuesto, double descuento) {
        impuesto = impuesto / 100;   // convertir a porcentaje real
        descuento = descuento / 100; // convertir a porcentaje real
        return precioBase + (precioBase * impuesto) - (precioBase * descuento);
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double precioBase, impuesto, descuento;

        System.out.print("Ingrese el precio base del producto: ");
        precioBase = entrada.nextDouble();

        System.out.print("Ingrese el impuesto en porcentaje (Ejemplo: 10 para 10%): ");
        impuesto = entrada.nextDouble();

        System.out.print("Ingrese el descuento en porcentaje (Ejemplo: 5 para 5%): ");
        descuento = entrada.nextDouble();

        double precioFinal = calcularPrecioFinal(precioBase, impuesto, descuento);

        System.out.println("\nEl precio final del producto es: " + precioFinal);
    }
}
