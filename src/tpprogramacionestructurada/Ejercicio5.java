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
public class Ejercicio5 {
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero;
        int sumaPares = 0;

        System.out.println("Ingresa numeros. Para terminar escribe 0.");

        System.out.print("Numero: ");
        numero = entrada.nextInt();

        while (numero != 0) {
            if (numero % 2 == 0) {        // si es par
                sumaPares += numero;      // se suma
            }

            System.out.print("Numero: ");
            numero = entrada.nextInt();   // volver a pedir
        }

        System.out.println("La suma total de los numeros pares ingresados es: " + sumaPares);
    }
}