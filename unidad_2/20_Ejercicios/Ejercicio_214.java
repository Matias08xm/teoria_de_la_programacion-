package Ejercicios_u2;
import java.util.Scanner;

public class Ejercicio_214 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int clientes = 0, continuar = 0;
        float promedio = 0.0f;

        do {
            System.out.print("Ingrese la cantidad de clientes: ");
            clientes = sc.nextInt();

            int total = 0;
            int validos = 0;
            int rechazados = 0;
            int suma = 0;
            int mayor = 0;
            int menor = 10001;
            int sin_saldo = 0;
            int bajo = 0;
            int medio = 0;
            int alto = 0;

            for (int i = 1; i <= clientes; i++) {
                int saldo = 0;
                int cant_saldo = 0;

                System.out.println("\nCliente " + i);

                for (int j = 1; j <= 30; j++) {

                    System.out.println("Registro " + j);
                    System.out.print("Ingrese el saldo del cliente: ");
                    saldo = sc.nextInt();

                    while (saldo < 0 || saldo > 10000) {

                        System.out.println("Dato invalido, ingrese un valor entre 0 y 10000");
                        rechazados++;

                        System.out.print("Ingrese nuevamente el saldo: ");
                        saldo = sc.nextInt();
                    }

                    validos++;
                    total++;
                    suma = suma + saldo;
                    cant_saldo = cant_saldo + saldo;

                    if (saldo > mayor) {
                        mayor = saldo;
                    }

                    if (saldo < menor) {
                        menor = saldo;
                    }

                    if (saldo == 0) {
                        System.out.println("Clasificacion: sin saldo");
                        System.out.println("Situacion: cuenta sin fondos");
                        sin_saldo++;

                    } else if (saldo > 0 && saldo <= 3000) {
                        System.out.println("Clasificacion: bajo");
                        System.out.println("Situacion: saldo insuficiente");
                        bajo++;

                    } else if (saldo > 3000 && saldo <= 7000) {
                        System.out.println("Clasificacion: medio");
                        System.out.println("Situacion: saldo moderado");
                        medio++;

                    } else {
                        System.out.println("Clasificacion: alto");
                        System.out.println("Situacion: saldo favorable");
                        alto++;
                    }
                }
                 System.out.println("\nCantidad de saldo del cliente " + i + ": $"+cant_saldo);
            }

            promedio = (float) suma / total;

            int clasificacion = 0;

            if (promedio == 0) {
                clasificacion = 1;
            } else if (promedio > 0 && promedio <= 3000) {
                clasificacion = 2;
            } else if (promedio > 3000 && promedio <= 7000) {
                clasificacion = 3;
            } else {
                clasificacion = 4;
            }

            switch (clasificacion) {

                case 1:
                    System.out.println("Clasificacion final: sin saldo");
                    break;

                case 2:
                    System.out.println("Clasificacion final: bajo");
                    break;

                case 3:
                    System.out.println("Clasificacion final: medio");
                    break;

                case 4:
                    System.out.println("Clasificacion final: alto");
                    break;
            }

            System.out.println("\nInforme Final:");
            System.out.println("Total procesado: " + total);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio general: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);

            System.out.println("\nClasificacion final de saldos:");
            System.out.println("Sin saldo: " + sin_saldo);
            System.out.println("Saldo bajo: " + bajo);
            System.out.println("Saldo medio: " + medio);
            System.out.println("Saldo alto: " + alto);

            System.out.print("\n¿Desea realizar otra operacion? (No = 0 / Si = 1): ");
            continuar = sc.nextInt();

        } while (continuar == 1);
        sc.close();
    }
}