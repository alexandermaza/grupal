/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.codigos;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Codigos4 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        

        double[] promedios = {10, 10, 9.1, 7, 6.1, 4, 8};
        String[] estudiantes = {"Kimberly Gonzalez", "Mark Hogan",
            "Teresa Martinez", "Julia Johnson", "Mark Cook", "Jennifer Manning",
            "Juan Vasquez"};
        String[] promediosCualitativos = new String[7];
        String cadenaFinal = "";

        // Generar el promedio cualitativo de cada estudiante
        for (int i = 0; i < promedios.length; i++) {
            if (promedios[i] >= 0 && promedios[i] < 6) {
                promediosCualitativos[i] = "Regular";
            } else if (promedios[i] >= 6 && promedios[i] < 9) {
                promediosCualitativos[i] = "Bueno";
            } else if (promedios[i] >= 9 && promedios[i] <= 10) {
                promediosCualitativos[i] = "Sobresaliente";
            }
        }

        // Armar el reporte
        for (int i = 0; i < estudiantes.length; i++) {
            cadenaFinal = String.format("%s%s promedio: %.2f "
                    + "promedio cualitativo %s\n",
                    cadenaFinal, estudiantes[i], promedios[i],
                    promediosCualitativos[i]);
        }

        System.out.printf("%s", cadenaFinal);

    }

}
