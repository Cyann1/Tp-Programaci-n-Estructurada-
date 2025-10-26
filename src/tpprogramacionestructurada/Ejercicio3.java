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
public class Ejercicio3 {
    
    public static String clasificarEdad(int edad) {
        if (edad < 12) {
            return "Niño";
        } else if (edad >= 12 && edad <= 17) {
            return "Adolescente";
        } else if (edad >= 18 && edad <= 59) {
            return "Adulto";
        } else {
            return "Adulto mayor";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char continuar;

        // --- Ciclo para repetir el proceso si el usuario lo desea ---
        do {
            System.out.print("Ingrese su edad: ");
            int edad = sc.nextInt();

            String etapa = clasificarEdad(edad); // Llamada a la función
            System.out.println("Etapa de vida: " + etapa);

            System.out.print("\n¿Desea clasificar otra edad? (s/n): ");
            continuar = sc.next().toLowerCase().charAt(0);
            System.out.println();

        } while (continuar == 's');
    
    }
}
