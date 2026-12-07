package org.example;
import java.util.Scanner;

class Calificaciones {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("==========================");
        System.out.println();
        System.out.println("TERCER EXAMEN DEPARTAMENTAL");
        System.out.println();
        System.out.println("==========================");
        System.out.println();

        System.out.println("Alumno: Baeza Mendoza Diego");
        System.out.println("Boleta: 2026090490");
        System.out.println("Grupo: 3IM10");
        System.out.println("Proyecto: Sistema de control de calificaciones escolares");

        System.out.println("======================================== ");
        System.out.println("CONFIGURACIÓN DEL SISTEMA");
        System.out.println("======================================== ");

        System.out.print("Número de alumnos: ");
        int alumnos = sc.nextInt();

        System.out.print("Número de materias: ");
        int materias = sc.nextInt();
        sc.nextLine();

        String[] nombres = new String[alumnos];
        String[] nombresMaterias = new String[materias];
        double[][] calif = new double[alumnos][materias];


        for (int i = 0; i < materias; i++) {
            System.out.print("Nombre de la materia " + (i + 1) + ": ");
            nombresMaterias[i] = sc.nextLine();
        }


        for (int i = 0; i < alumnos; i++) {
            System.out.print("Nombre del alumno " + (i + 1) + ": ");
            nombres[i] = sc.nextLine();
        }


        for (int i = 0; i < alumnos; i++) {
            System.out.println("\nAlumno: " + nombres[i]);

            for (int j = 0; j < materias; j++) {
                System.out.print("Calificación en " + nombresMaterias[j] + ": ");
                calif[i][j] = sc.nextDouble();
            }
        }


        System.out.println("\nPROMEDIOS");

        for (int i = 0; i < alumnos; i++) {
            double suma = 0;

            for (int j = 0; j < materias; j++) {
                suma += calif[i][j];
            }

            double promedio = suma / materias;

            System.out.println(nombres[i] + ": " + promedio);
        }

        sc.close();
    }
}
