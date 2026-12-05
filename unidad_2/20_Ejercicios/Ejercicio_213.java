package Ejercicios_u2;
import java.util.Scanner;

public class Ejercicio_213 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int productos = 0, continuar = 0;
        float promedio = 0.0f;

        do {
            System.out.println("Ingrese la cantidad de productos: ");
            productos = sc.nextInt();

            int total = 0;
            int validos = 0;
            int rechazados = 0;
            int suma = 0;
            int mayor = 0;
            int menor = 1001;
            int agotado = 0;
            int bajo = 0;
            int medio = 0;
            int alto = 0;

            for (int i = 1; i <= productos; i++) {
                int stock = 0;
                int cantidad_prod = 0;

                System.out.println("\nProducto " + i);

                for (int j = 1; j <= 30; j++) {

                    System.out.println("Registro " + j);
                    System.out.print("Ingrese las unidades del producto: ");
                    stock = sc.nextInt();

                    while (stock < 0 || stock > 1000) {

                        System.out.print("Dato invalido, ingrese un valor entre 0 y 1000");
                        rechazados++;

                        System.out.print("Ingrese nuevamente las unidades: ");
                        stock = sc.nextInt();
                    }

                    validos++;
                    total++;
                    suma = suma + stock;
                    cantidad_prod = cantidad_prod + stock;

                    if (stock > mayor) {
                        mayor = stock;
                    }

                    if (stock < menor) {
                        menor = stock;
                    }

                    if (stock == 0) {
                        System.out.println("Clasificacion: agotado");
                        System.out.println("Situacion: necesita reposicion");
                        agotado++;

                    } else if (stock > 0 && stock <= 300) {
                        System.out.println("Clasificacion: bajo");
                        System.out.println("Situacion: unidades insuficientes");
                        bajo++;

                    } else if (stock > 300 && stock <= 700) {
                        System.out.println("Clasificacion: medio");
                        System.out.println("Situacion: unidades disponibles");
                        medio++;

                    } else {
                        System.out.println("Clasificacion: alto");
                        System.out.println("Situacion: unidades suficientes");
                        alto++;
                    }
                }
                System.out.println("\nTotal de unidades del producto " + i + ":"+cantidad_prod);
            }

            promedio = (float) suma / total;

            int clasificacion = 0;

            if (promedio == 0) {
                clasificacion = 1;
            } else if (promedio > 0 && promedio <= 300) {
                clasificacion = 2;
            } else if (promedio > 300 && promedio <= 700) {
                clasificacion = 3;
            } else {
                clasificacion = 4;
            }

            switch (clasificacion) {

                case 1:
                    System.out.println("Clasificacion final: agotado");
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
            System.out.println("Registros validos: " +validos);
            System.out.println("Registros rechazados: " +rechazados);
            System.out.println("Promedio general: " +promedio);
            System.out.println("Mayor valor: " +mayor);
            System.out.println("Menor valor: " +menor);

            System.out.println("\nClasificacion final del inventario:");
            System.out.println("Agotados: " +agotado);
            System.out.println("Unidades bajo: " +bajo);
            System.out.println("Unidades medio: " +medio);
            System.out.println("Unidades alto: " +alto);

            System.out.print("\n¿Desea realizar otra operacion? (No = 0 / Si = 1): ");
            continuar = sc.nextInt();

        } while (continuar == 1);

        sc.close();
    }
}