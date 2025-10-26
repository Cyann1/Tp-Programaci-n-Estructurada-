/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpprogramacionestructurada;

/**
 *
 * @author gonza
 */
public class Ejercicio13 {
    
    // Función recursiva para mostrar los precios originales
    public static void mostrarPrecios(double[] precios, int indice) {
        if (indice == precios.length) {
            return; // Caso base: fin del array
        }
        System.out.println("Precio: $" + precios[indice]);
        mostrarPrecios(precios, indice + 1); // Llamada recursiva al siguiente índice
    }

    // Función recursiva para mostrar los precios modificados
    public static void mostrarPreciosModificados(double[] precios, int indice) {
        if (indice == precios.length) {
            return;
        }
        System.out.println("Precio: $" + precios[indice]);
        mostrarPreciosModificados(precios, indice + 1);
    }

    public static void main(String[] args) {

        // a. Declarar e inicializar el array con precios
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};

        // b. Mostrar precios originales con función recursiva
        System.out.println("Precios originales:");
        mostrarPrecios(precios, 0);

        // c. Modificar el precio de un producto específico (por ejemplo, el tercero)
        precios[2] = 129.99;

        // d. Mostrar precios modificados con otra función recursiva
        System.out.println("Precios modificados:");
        mostrarPreciosModificados(precios, 0);
    }
}
