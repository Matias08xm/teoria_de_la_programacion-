package Ejercicios_u2;
import java.util.Scanner;

public class Ejercicio_212 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int vendedores = 0, continuar = 0;
        float promedio = 0.0f;

        do {
            System.out.print("Ingrese la cantidad de vendedores: ");
            vendedores = sc.nextInt();

            int total = 0;
            int validos = 0;
            int rechazados = 0;
            float suma = 0.0f;
            float mayor = 0.0f;
            float menor = 5000;
            int bajo = 0;
            int medio = 0;
            int alto = 0;

            for (int i = 1; i <= vendedores; i++) {
                float ventas = 0.0f;
                float dolares = 0.0f;

                System.out.println("\nVendedor " + i);

                for (int j = 1; j <= 30; j++) {

                    System.out.println("\nRegistro " + j);
                    System.out.println("Ingrese el total vendido: ");
                    ventas = sc.nextFloat();

                    while (ventas < 100 || ventas > 5000) {

                        System.out.println("Dato invalido, ingrese un valor entre 100 y 5000");

                        rechazados++;

                        System.out.print("Ingrese nuevamente el total vendido: ");
                        ventas = sc.nextFloat();
                    }

                    validos++;
                    total++;
                    suma = suma + ventas;
                    dolares = dolares + ventas;

                    if (ventas > mayor) {
                        mayor = ventas;
                    }

                    if (ventas < menor) {
                        menor = ventas;
                    }

                    if (ventas <= 1000) {
                        System.out.println("Clasificacion: baja");
                        System.out.println("Rendimiento: ventas bajas");
                        bajo++;
                        
                    } else if (ventas > 1000 && ventas <= 3000) {
                        System.out.println("Clasificacion: media");
                        System.out.println("Rendimiento: ventas favorables");
                        medio++;
  
                    } else {
                        System.out.println("Clasificacion: alta");
                        System.out.println("Rendimiento: ventas altas");
                        alto++;
                    }
                }

                System.out.println("\nTotal vendido por el vendedor " + i + ": $" + dolares);
            }

            promedio = suma / total;

            int clasificacion = 0;

            if (promedio <= 1000) {
                clasificacion = 1;
            } else if (promedio > 1000 && promedio <= 3000) {
                clasificacion = 2;
            } else {
                clasificacion = 3;
            }

            switch (clasificacion) {

                case 1:
                    System.out.println("\nClasificacion final: baja");
                    break;

                case 2:
                    System.out.println("\nClasificacion final: media");
                    break;

                case 3:
                    System.out.println("\nClasificacion final: alta");
                    break;
            }

            System.out.println("\nInforme Final:");
            System.out.println("Total de registros procesados: " + total);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio de ventas: $" + promedio);
            System.out.println("Mayor venta: $" + mayor);
            System.out.println("Menor venta: $" + menor);

            System.out.println("\nClasificacion de registros:");
            System.out.println("Baja: " + bajo);
            System.out.println("Media: " + medio);
            System.out.println("Alta: " + alto);

            System.out.print("\n¿Desea realizar otra operacion? (No = 0 / Si = 1): ");
            continuar = sc.nextInt();

        } while (continuar == 1);

        sc.close();
    }
}