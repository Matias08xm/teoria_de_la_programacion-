package Ejercicios_u2;
import java.util.Scanner;

public class Ejercicio_215 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int operarios = 0, continuar = 0;
        float promedio = 0.0f;

        do {
            System.out.print("Ingrese la cantidad de operarios: ");
            operarios = sc.nextInt();

            int total = 0;
            int validos = 0;
            int rechazados = 0;
            int suma = 0;
            int mayor = 0;
            int menor = 2001;
            int baja = 0;
            int media = 0;
            int alta = 0;

            for (int i = 1; i <= operarios; i++) {
                int produccion = 0;
                int cant_produccion = 0;

                System.out.println("\nOperario " + i);

                for (int j = 1; j <= 30; j++) {

                    System.out.println("Registro " + j);
                    System.out.print("Ingrese la produccion en unidades: ");
                    produccion = sc.nextInt();

                    while (produccion < 10 || produccion > 2000) {

                        System.out.println("Dato invalido, ingrese un valor entre 10 y 2000");
                        rechazados++;

                        System.out.print("Ingrese nuevamente la produccion: ");
                        produccion = sc.nextInt();
                    }

                    validos++;
                    total++;
                    suma = suma + produccion;
                    cant_produccion = cant_produccion + produccion;

                    if (produccion > mayor) {
                        mayor = produccion;
                    }

                    if (produccion < menor) {
                        menor = produccion;
                    }

                    if (produccion >= 10 && produccion <= 500) {
                        System.out.println("Clasificacion: baja");
                        System.out.println("Situacion: produccion baja");
                        baja++;
                    } else if (produccion > 500 && produccion <= 1200) {
                        System.out.println("Clasificacion: media");
                        System.out.println("Situacion: produccion moderada");
                        media++;
                    } else {
                        System.out.println("Clasificacion: alta");
                        System.out.println("Situacion: produccion favorable");
                        alta++;
                    }
                }

                System.out.println("\nCantidad de produccion del operario " +i+ ": " +cant_produccion+ " unidades");
            }

            promedio = (float) suma / total;

            int clasificacion = 0;

            if (promedio >= 10 && promedio <= 500) {
                clasificacion = 1;
            } else if (promedio > 500 && promedio <= 1200) {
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
            System.out.println("Promedio general: " +promedio);
            System.out.println("Mayor valor: " +mayor);
            System.out.println("Menor valor: " +menor);

            System.out.println("\nClasificacion final de produccion:");
            System.out.println("Produccion baja: " +baja);
            System.out.println("Produccion media: " +media);
            System.out.println("Produccion alta: " +alta);

            System.out.print("\n¿Desea realizar otra operacion? (No = 0 / Si = 1): ");
            continuar = sc.nextInt();

        } while (continuar == 1);
        sc.close();
    }
}