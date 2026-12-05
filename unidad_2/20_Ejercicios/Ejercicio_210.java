package Ejercicios_u2;
import java.util.Scanner;

public class Ejercicio_210 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int repartidores = 0, paquetes = 0, continuar = 0;
        float promedio = 0.0f;

        do {
            System.out.println("Ingrese la cantidad de repartidores: ");
            repartidores = sc.nextInt();

            int total = 0;
            int validos = 0;
            int rechazados = 0;
            int suma = 0;
            int mayor = 0;
            int menor = 500;
            int bajo = 0;
            int medio = 0;
            int alto = 0;

            for (int i = 1; i <= repartidores; i++) {
                int entregas = 0;

                System.out.println("\nRepartidor " +i);

                for (int j = 1; j <= 25; j++) {

                    System.out.println("Registro " +j);
                    System.out.print("Ingrese las entregas realizadas: ");
                    paquetes = sc.nextInt();

                    while (paquetes < 0 || paquetes > 500) {

                        System.out.println("Dato invalido, ingrese un valor entre 0 y 500");
                        rechazados++;

                        System.out.print("Ingrese nuevamente las entregas: ");
                        paquetes = sc.nextInt();
                    }

                    validos++;
                    total++;
                    suma = suma + paquetes;
                    entregas = entregas + paquetes;

                    if (paquetes > mayor) {
                        mayor = paquetes;
                    }
                    if (paquetes < menor) {
                        menor = paquetes;
                    }

                    if (paquetes <= 100) {
                        System.out.println("Clasificacion: baja");
                        bajo++;

                        if (paquetes == 0) {
                            System.out.println("Situacion: sin entregas");
                        } else {
                            System.out.println("Situacion: pocas entregas");
                        }

                    } else if (paquetes > 100 && paquetes <= 400) {
                        System.out.println("Clasificacion: media");
                        System.out.println("Situacion: entregas regulares");
                        medio++;

                    }else {
                        System.out.println("Clasificacion: alta");
                        System.out.println("Situacion: buen cumplimiento");
                        alto++;
                        }
                }

                System.out.println("\nTotal de entregas del repartidor " +i+ ": " +entregas);
            }

            promedio = (float) suma / total;

            int clasificacion = 0;

            if (promedio <= 100) {
                clasificacion = 1;
            } else if (promedio > 100 && promedio <= 400) {
                clasificacion = 2;
            } else {
                clasificacion = 3;
            }

            switch (clasificacion) {

                case 1:
                    System.out.println("Clasificacion final: baja");
                    break;

                case 2:
                    System.out.println("Clasificacion final: media");
                    break;

                case 3:
                    System.out.println("Clasificacion final: alta");
                    break;
            }

            System.out.println("\nInforme Final:");
            System.out.println("Total procesado: " +total);
            System.out.println("Registros validos: " +validos);
            System.out.println("Registros rechazados: " +rechazados);
            System.out.println("Promedio: " +promedio);
            System.out.println("Mayor valor: " +mayor);
            System.out.println("Menor valor: " +menor);

            System.out.println("\nClasificacion final de entregas:");
            System.out.println("Bajo: " +bajo);
            System.out.println("Medio: " +medio);
            System.out.println("Alto: " +alto);

            System.out.print("\n¿Desea realizar otra operacion? (No = 0 / Si = 1): ");
            continuar = sc.nextInt();

        } while (continuar == 1);

        sc.close();
    }
}