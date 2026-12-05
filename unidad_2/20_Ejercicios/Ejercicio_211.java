package Ejercicios_u2;
import java.util.Scanner;

public class Ejercicio_211 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int estudiantes = 0, continuar = 0;
        float promedio = 0.0f;

        do {
            System.out.print("Ingrese la cantidad de estudiantes: ");
            estudiantes = sc.nextInt();

            int total = 0;
            int validos = 0;
            int rechazados = 0;
            int suma = 0;
            int mayor = 0;
            int menor = 100;
            int bajo = 0;
            int bueno = 0;
            int excelete = 0;

            for (int i = 1; i <= estudiantes; i++) {
                int puntos = 0;

                System.out.println("\nEstudiante " +i);

                for (int j = 1; j <= 30; j++) {

                    System.out.println("Registro " +j);
                    System.out.print("Ingrese el promedio del estudiante: ");
                    puntos = sc.nextInt();

                    while (puntos < 0 || puntos > 100) {

                        System.out.println("Dato invalido, ingrese un valor entre 0 y 100");
                        rechazados++;

                        System.out.print("Ingrese nuevamente el promedio: ");
                        puntos = sc.nextInt();
                    }

                    validos++;
                    total++;
                    suma = suma + puntos;

                    if (puntos > mayor) {
                        mayor = puntos;
                    }
                    if (puntos < menor) {
                        menor = puntos;
                    }

                    if (puntos < 70) {
                        System.out.println("Clasificacion: baja");
                        System.out.println("Situacion: rendimiento bajo");
                        bajo++;

                    } else if (puntos >= 70 && puntos < 90) {
                        System.out.println("Clasificacion: bueno");
                        System.out.println("Situacion: buen rendimiento");
                        bueno++;
                        
                    } else {
                        System.out.println("Clasificacion: excelente");
                        System.out.println("Situacion: rendimiento excelente");
                        excelete++;
                    }
                }
            }

            promedio = (float) suma / total;

            int clasificacion = 0;

            if (promedio < 70) {
                clasificacion = 1;
            } else if (promedio >= 70 && promedio < 90) {
                clasificacion = 2;
            } else {
                clasificacion = 3;
            }

            switch (clasificacion) {

                case 1:
                    System.out.println("Clasificacion final: baja");
                    break;

                case 2:
                    System.out.println("Clasificacion final: bueno");
                    break;

                case 3:
                    System.out.println("Clasificacion final: excelente");
                    break;
            }

            System.out.println("\nInforme Final:");
            System.out.println("Total procesado: " +total);
            System.out.println("Registros validos: " +validos);
            System.out.println("Registros rechazados: " +rechazados);
            System.out.println("Promedio general: " +promedio);
            System.out.println("Mayor valor: " +mayor);
            System.out.println("Menor valor: " +menor);

            System.out.println("\nClasificacion final de puntajes:");
            System.out.println("Bajo: " +bajo);
            System.out.println("Medio: " +bueno);
            System.out.println("Alto: " +excelete);

            System.out.print("\n¿Desea realizar otra operacion? (No = 0 / Si = 1): ");
            continuar = sc.nextInt();

        } while (continuar == 1);

        sc.close();
    }
}