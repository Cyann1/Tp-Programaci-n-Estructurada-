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
public class Ejercicio10 {
    
    // Método para actualizar el stock
    public static int actualizarStock(int stockActual, int cantidadVendida, int cantidadRecibida) {
        int nuevoStock = stockActual - cantidadVendida + cantidadRecibida;
        return nuevoStock;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int stockActual, cantidadVendida, cantidadRecibida;

        System.out.print("Ingrese el stock actual: ");
        stockActual = entrada.nextInt();

        System.out.print("Ingrese la cantidad vendida: ");
        cantidadVendida = entrada.nextInt();

        System.out.print("Ingrese la cantidad recibida: ");
        cantidadRecibida = entrada.nextInt();

        int stockActualizado = actualizarStock(stockActual, cantidadVendida, cantidadRecibida);

        System.out.println("\nEl stock actualizado es: " + stockActualizado);
    }
}
