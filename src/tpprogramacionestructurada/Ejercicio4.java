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
public class Ejercicio4 {
    
    public static double obtenerDescuento(char categoria) {
        switch (Character.toUpperCase(categoria)) {
            case 'A':
                return 0.10; // 10%
            case 'B':
                return 0.15; // 15%
            case 'C':
                return 0.20; // 20%
            default:
                return 0.0;  // Sin descuento si no coincide
        }
    }

    // --- Función para calcular el precio final ---
    public static double calcularPrecioFinal(double precio, double descuento) {
        return precio - (precio * descuento);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char continuar;

        // --- Ciclo para repetir el proceso si el usuario lo desea ---
        do {
            System.out.print("Ingrese el precio del producto: ");
            double precio = sc.nextDouble();

            System.out.print("Ingrese la categoria (A, B o C): ");
            char categoria = sc.next().toUpperCase().charAt(0);

            double descuento = obtenerDescuento(categoria);
            double montoDescuento = precio * descuento;
            double precioFinal = calcularPrecioFinal(precio, descuento);

            System.out.println("\n--- Detalle del calculo ---");
            System.out.println("Categoria: " + categoria);
            System.out.println("Precio original: $" + precio);
            System.out.println("Descuento aplicado: $" + montoDescuento);
            System.out.println("Precio final: $" + precioFinal);

            System.out.print("\nDesea calcular otro descuento? (s/n): ");
            continuar = sc.next().toLowerCase().charAt(0);
            System.out.println();

        } while (continuar == 's');

    }
}
