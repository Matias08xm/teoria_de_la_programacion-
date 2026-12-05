package Ejercicios_u2;
import java.util.Scanner;

public class Ejercicio_217 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int lectores = 0, continuar = 0;
        float promedio = 0.0f;

        do {
            System.out.print("Ingrese la cantidad de lectores: ");
            lectores = sc.nextInt();

            int total = 0;
            int validos = 0;
            int rechazados = 0;
            int suma = 0;
            int mayor = 0;
            int menor = 31;
            int sin_prestamos = 0;
            int bajo = 0;
            int medio = 0;
            int alto = 0;

            for (int i = 1; i <= lectores; i++) {
                int libros = 0;
                int cant_libros = 0;

                System.out.println("\nLector " + i);

                for (int j = 1; j <= 30; j++) {

                    System.out.println("Registro " +j);
                    System.out.print("Ingrese la cantidad de libros prestados: ");
                    libros = sc.nextInt();

                    while (libros < 0 || libros > 30) {

                        System.out.println("Dato invalido, ingrese un valor entre 0 y 30");
                        rechazados++;

                        System.out.print("Ingrese nuevamente la cantidad de libros: ");
                        libros = sc.nextInt();
                    }

                    validos++;
                    total++;
                    suma = suma + libros;
                    cant_libros = cant_libros + libros;

                    if (libros > mayor) {
                        mayor = libros;
                    }

                    if (libros < menor) {
                        menor = libros;
                    }

                    if (libros == 0) {
                        System.out.println("Clasificacion: sin prestamos");
                        System.out.println("Situacion: lector sin libros prestados");
                        sin_prestamos++;

                    } else if (libros >= 1 && libros <= 10) {
                        System.out.println("Clasificacion: prestamos bajos");
                        System.out.println("Situacion: pocos libros prestados");
                        bajo++;

                    } else if (libros > 10 && libros <= 20) {
                        System.out.println("Clasificacion: prestamos medios");
                        System.out.println("Situacion: libros prestados regulares");
                        medio++;

                    } else {
                        System.out.println("Clasificacion: prestamos altos");
                        System.out.println("Situacion: libros prestados elevados");
                        alto++;
                    }
                }

                System.out.println("\nCantidad de libros del lector " +i+ ": " +cant_libros);
            }

            promedio = (float) suma / total;

            int clasificacion = 0;

            if (promedio == 0) {
                clasificacion = 1;
            } else if (promedio > 0 && promedio <= 10) {
                clasificacion = 2;
            } else if (promedio > 10 && promedio <= 20) {
                clasificacion = 3;
            } else {
                clasificacion = 4;
            }

            switch (clasificacion) {

                case 1:
                    System.out.println("Clasificacion final: sin prestamos");
                    break;

                case 2:
                    System.out.println("Clasificacion final: prestamos bajos");
                    break;

                case 3:
                    System.out.println("Clasificacion final: prestamos medios");
                    break;

                case 4:
                    System.out.println("Clasificacion final: prestamos altos");
                    break;
            }

            System.out.println("\nInforme Final:");
            System.out.println("Total procesado: " +total);
            System.out.println("Registros validos: " +validos);
            System.out.println("Registros rechazados: " +rechazados);
            System.out.println("Promedio general: " +promedio);
            System.out.println("Mayor valor: " +mayor);
            System.out.println("Menor valor: " +menor);

            System.out.println("\nClasificacion final de prestamos:");
            System.out.println("Sin prestamos: " +sin_prestamos);
            System.out.println("Prestamos bajos: " +bajo);
            System.out.println("Prestamos medios: " +medio);
            System.out.println("Prestamos altos: " +alto);

            System.out.print("\n¿Desea realizar otra operacion? (No = 0 / Si = 1): ");
            continuar = sc.nextInt();

        } while (continuar == 1);

        sc.close();
    }
}