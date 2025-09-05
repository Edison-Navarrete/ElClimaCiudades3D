/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.elclimaciudades3d;

/**
 *
 * @author Edison Navarrete
 */
public class ElClimaCiudades3D {

    public static void main(String[] args) {
        String[] ciudades = {
            "Guayaquil", "Quito", "Cuenca",
            "Santa Elena", "General Villamil", "Esmeraldas"
        };

        String[] diasSemana = {
            "Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"
        };

        int semanas = 1;

        // Matriz 3D: ciudades x semanas x dias
        double[][][] temperaturas = new double[ciudades.length][semanas][diasSemana.length];

        // Datos reales de temperaturas por ciudad y dia
        double[][] datosSemana = {
            {26.7, 27.2, 28.3, 28.9, 29.4, 30.0, 29.1}, // Guayaquil
            {14.5, 15.2, 16.1, 16.7, 17.0, 17.5, 16.8}, // Quito
            {22.6, 24.6, 25.6, 27.8, 26.7, 27.6, 22.0}, // Cuenca
            {21.0, 21.5, 22.0, 22.5, 23.0, 23.5, 23.0}, // Santa Elena
            {24.0, 24.5, 25.0, 25.5, 26.0, 26.5, 26.0}, // General Villamil
            {25.0, 25.5, 26.0, 26.5, 27.0, 27.5, 27.0}  // Esmeraldas
        };

        // Llenar la matriz con los datos
        for (int c = 0; c < ciudades.length; c++) {
            for (int s = 0; s < semanas; s++) {
                for (int d = 0; d < diasSemana.length; d++) {
                    temperaturas[c][s][d] = datosSemana[c][d];
                }
            }
        }

        // Mostrar temperaturas y calcular promedios
        for (int c = 0; c < ciudades.length; c++) {
            System.out.println("Ciudad: " + ciudades[c]);
            for (int s = 0; s < semanas; s++) {
                double suma = 0;
                System.out.println("  Semana " + (s + 1) + ":");
                for (int d = 0; d < diasSemana.length; d++) {
                    double temp = temperaturas[c][s][d];
                    suma += temp;
                    System.out.println("    " + diasSemana[d] + ": " + temp + " C");
                }
                double promedio = suma / diasSemana.length;
                System.out.printf("  -> Promedio semanal: %.2f C%n%n", promedio);
            }
        }
    }
}
