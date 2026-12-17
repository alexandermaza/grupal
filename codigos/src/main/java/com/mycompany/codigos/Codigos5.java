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
public class Codigos5 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        int[] ventas = new int[5];
        String[] dias = new String[5];
        String reporte = "";

        dias[0] = "Lunes";
        dias[1] = "Martes";
        dias[2] = "Miércoles";
        dias[3] = "Jueves";
        dias[4] = "Viernes";

        for (int i = 0; i < ventas.length; i++) {
            System.out.printf("Ingrese el valor de ventas del día %s\n",
                    dias[i]);
            ventas[i] = entrada.nextInt();

            while (ventas[i] < 0) {
                System.out.println("Valor inválido, ingrese un número "
                        + "mayor o igual a 0");
                ventas[i] = entrada.nextInt();
            }
        }

        for (int i = 0; i < ventas.length; i++) {
            reporte = String.format("%s- %s $%d\n", reporte, dias[i],
                    ventas[i]);
        }

        System.out.printf("%s", reporte);
    }

}
