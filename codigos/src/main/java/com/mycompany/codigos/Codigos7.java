/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.codigos;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Codigos7 {

    public class DiferenciaPromedio {

        public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);

            double[] numeros = new double[10];
            double suma = 0;
            double promedio;

            // Ingresar los 10 números
            for (int i = 0; i < 10; i++) {
                System.out.print("Ingrese el numero " + (i + 1) + ": ");
                numeros[i] = entrada.nextDouble();
                suma += numeros[i];
            }

            // Calcular el promedio
            promedio = suma / 10;

            System.out.println("\nPromedio: " + promedio);

            System.out.println("\nNumero\tDiferencia respecto al promedio");

            // Mostrar los números y sus diferencias
            for (int i = 0; i < 10; i++) {
                double diferencia = numeros[i] - promedio;

                System.out.println(numeros[i] + "\t" + diferencia);
            }
        }
    }
}
