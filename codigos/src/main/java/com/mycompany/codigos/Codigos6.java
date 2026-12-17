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
public class Codigos6 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String[] cafes = {"Café tradicional", "Café francés", "Café alemán"};
        double[] precios = {1.5, 2.1, 2.3};

        String reporte = "El usuario ha comprado:\n\n";
        double totalPagar = 0;
        boolean bandera = true;
        int opcion;
        int tazas;
        double subtotal;
        String salida;

        while (bandera) {
            System.out.println("Seleccione el producto que desea comprar:");
            for (int i = 0; i < cafes.length; i++) {
                System.out.printf("%d. %s ($%.2f)\n", i + 1, cafes[i],
                        precios[i]);
            }
            opcion = entrada.nextInt();

            while (opcion < 1 || opcion > 3) {
                System.out.println("Opción inválida, seleccione entre 1 y 3:");
                opcion = entrada.nextInt();
            }

            System.out.printf("Ingrese el número de tazas de %s:\n",
                    cafes[opcion - 1]);
            tazas = entrada.nextInt();

            while (tazas <= 0) {
                System.out.println("Valor inválido, ingrese un número mayor"
                        + " a 0:");
                tazas = entrada.nextInt();
            }

            subtotal = tazas * precios[opcion - 1];
            totalPagar = totalPagar + subtotal;

            reporte = String.format("%s  %s (%d t), valor a cancelar $%.1f\n",
                    reporte, cafes[opcion - 1], tazas, subtotal);

            System.out.printf("Subtotal de este pedido: $%.2f\n", subtotal);

            entrada.nextLine(); // Limpiar el buffer
            System.out.println("¿Desea realizar otro pedido? (s/n):");
            salida = entrada.nextLine();

            if (salida.equalsIgnoreCase("n")) {
                bandera = false;
            }
        }

        reporte = String.format("%s\nTotal a pagar: %.1f\n", reporte,
                totalPagar);
        System.out.printf("\n%s", reporte);
    }
}
