package Ejercicios_u2;
import java.util.Scanner;

public class Ejercicio_218 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int medidores = 0, continuar = 0;
        float promedio = 0.0f;

        do {
            System.out.print("Ingrese la cantidad de medidores: ");
            medidores = sc.nextInt();

            int total = 0;
            int validos = 0;
            int rechazados = 0;
            int suma = 0;
            int mayor = 0;
            int menor = 1001;
            int bajo = 0;
            int medio = 0;
            int alto = 0;

            for (int i = 1; i <= medidores; i++) {
                int consumo = 0;
                int cant_consumo = 0;

                System.out.println("\nMedidor " +i);

                for (int j = 1; j <= 30; j++) {

                    System.out.println("Registro " +j);
                    System.out.print("Ingrese el consumo en kilovatios hora: ");
                    consumo = sc.nextInt();

                    while (consumo < 1 || consumo > 1000) {

                        System.out.println("Dato invalido, ingrese un valor entre 1 y 1000");
                        rechazados++;

                        System.out.print("Ingrese nuevamente el consumo: ");
                        consumo = sc.nextInt();
                    }

                    validos++;
                    total++;
                    suma = suma + consumo;
                    cant_consumo = cant_consumo + consumo;

                    if (consumo > mayor) {
                        mayor = consumo;
                    }

                    if (consumo < menor) {
                        menor = consumo;
                    }

                    if (consumo >= 1 && consumo <= 300) {
                        System.out.println("Clasificacion: bajo");
                        System.out.println("Situacion: consumo reducido");
                        bajo++;

                    } else if (consumo > 300 && consumo <= 700) {
                        System.out.println("Clasificacion: medio");
                        System.out.println("Situacion: consumo considerable");
                        medio++;

                    } else {
                        System.out.println("Clasificacion: alto");
                        System.out.println("Situacion: consumo elevado");
                        alto++;
                    }
                }

                System.out.println("\nConsumo total del medidor " +i+ ": " +cant_consumo+ " kWh");
            }

            promedio = (float) suma / total;

            int clasificacion = 0;

            if (promedio >= 1 && promedio <= 300) {
                clasificacion = 1;
            } else if (promedio > 300 && promedio <= 700) {
                clasificacion = 2;
            } else {
                clasificacion = 3;
            }

            switch (clasificacion) {

                case 1:
                    System.out.println("Clasificacion final: bajo");
                    break;

                case 2:
                    System.out.println("Clasificacion final: medio");
                    break;

                case 3:
                    System.out.println("Clasificacion final: alto");
                    break;
            }

            System.out.println("\nInforme Final:");
            System.out.println("Total procesado: " +total);
            System.out.println("Registros validos: " +validos);
            System.out.println("Registros rechazados: " +rechazados);
            System.out.println("Promedio general: " +promedio);
            System.out.println("Mayor valor: " +mayor+ " kWh");
            System.out.println("Menor valor: " +menor+ " kWh");

            System.out.println("\nClasificacion final de consumos:");
            System.out.println("Consumo bajo: " +bajo);
            System.out.println("Consumo medio: " +medio);
            System.out.println("Consumo alto: " +alto);

            System.out.print("\n¿Desea realizar otra operacion? (No = 0 / Si = 1): ");
            continuar = sc.nextInt();

        } while (continuar == 1);
        sc.close();
    }
}