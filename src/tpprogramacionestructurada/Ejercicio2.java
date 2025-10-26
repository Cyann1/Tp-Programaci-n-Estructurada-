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
public class Ejercicio2 {
    
    public static int cualEsMayor(int[] numeros) {
        int mayor = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }
        return mayor;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos números desea ingresar? ");
        int cantidad = sc.nextInt();

        int[] numeros = new int[cantidad];

 
        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingrese el número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        // --- funcion cual es mayor? ---
        int mayor = cualEsMayor(numeros);

        System.out.println("\nEl mayor es: " + mayor);

    } 
}
