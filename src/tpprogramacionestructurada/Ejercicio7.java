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
public class Ejercicio7 {
    
     public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int nota;

        do {
            System.out.print("Ingresa una nota entre 0 y 10: ");
            nota = entrada.nextInt();

            if (nota < 0 || nota > 10) {
                System.out.println("Valor invalido. Intentalo nuevamente.\n");
            }

        } while (nota < 0 || nota > 10);

        System.out.println("Nota valida ingresada: " + nota);
    }
    
}
