/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.codigos;

/**
 *
 * @author ASUS
 */
public class Codigos3 {

    public static void main(String[] args) {
        // TODO code application logic here
        int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        int suma = 0;
        int arriba = 0;
        int debajo = 0;
        double media;
        String cadenaFinal;

        for (int i = 0; i < arreglo.length; i++) {
            suma = suma + arreglo[i];
        }

        media = (double) suma / arreglo.length;

        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] > media) {
                arriba = arriba + 1;
            } else if (arreglo[i] < media) {
                debajo = debajo + 1;
            }
        }

        cadenaFinal = String.format("Media aritmética: %.2f\n"
                + "Elementos arriba de la media: %d\n"
                + "Elementos por debajo de la media: %d\n",
                media, arriba, debajo);

        System.out.printf("%s", cadenaFinal);
    }
}
