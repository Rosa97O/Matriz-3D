/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyectouea;

/**
 *
 * @author tech
 */
public class ProyectoUEA {

     public static void main(String[] args) {

        // Arreglos de ciudades, días y semanas
        String[] ciudades = {"Quito", "Cuenca", "Loja"};
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        String[] semanas = {"Semana 1", "Semana 2"};

        // Matriz 3D: [ciudad][semana][día]
        double[][][] temperaturas = {
            {   // Quito
                {24.5, 26.8, 35.7, 28.7, 37.2, 30.5, 27.5},  // Semana 1
                {22.5, 23.5, 36.3, 21.4, 30.7, 33.4, 26.3}   // Semana 2
            },
            {   // Cuenca
                {25.1, 24.0, 26.7, 27.8, 28.9, 29.0, 24.2},  // Semana 1
                {23.3, 22.8, 25.5, 26.2, 27.1, 26.8, 23.9}   // Semana 2
            },
            {   // Loja
                {21.8, 25.6, 33.2, 21.7, 31.8, 26.7, 24.1},  // Semana 1
                {20.5, 24.9, 30.1, 22.0, 29.6, 25.2, 21.8}   // Semana 2
            }
        };

        // Mostrar temperaturas y calcular promedios
        for (int c = 0; c < ciudades.length; c++) {
            System.out.println("Ciudad: " + ciudades[c]);
            for (int s = 0; s < semanas.length; s++) {
                double suma = 0;
                System.out.print("  " + semanas[s] + ": ");
                for (int d = 0; d < dias.length; d++) {
                    System.out.print(temperaturas[c][s][d] + (d < dias.length - 1 ? ", " : ""));
                    suma += temperaturas[c][s][d];
                }
                double promedio = suma / dias.length;
                System.out.printf("  -> Promedio: %.2f%n", promedio);
            }
            System.out.println();
        }
    }
}
