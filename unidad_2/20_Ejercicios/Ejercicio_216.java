package Ejercicios_u2;
import java.util.Scanner;

public class Ejercicio_216 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int conductores = 0, continuar = 0;
        float promedio = 0.0f;

        do {
            System.out.print("Ingrese la cantidad de conductores: ");
            conductores = sc.nextInt();

            int total = 0;
            int validos = 0;
            int rechazados = 0;
            int suma = 0;
            int mayor = 0;
            int menor = 501;
            int corta = 0;
            int media = 0;
            int larga = 0;

            for (int i = 1; i <= conductores; i++) {
                int distancia = 0;
                int cant_distancia = 0;

                System.out.println("\nConductor " +i);

                for (int j = 1; j <= 30; j++) {

                    System.out.println("Registro " +j);
                    System.out.print("Ingrese la distancia recorrida en kilometros: ");
                    distancia = sc.nextInt();

                    while (distancia < 1 || distancia > 500) {

                        System.out.println("Dato invalido, ingrese un valor entre 1 y 500");
                        rechazados++;

                        System.out.print("Ingrese nuevamente la distancia: ");
                        distancia = sc.nextInt();
                    }

                    validos++;
                    total++;
                    suma = suma + distancia;
                    cant_distancia = cant_distancia + distancia;

                    if (distancia > mayor) {
                        mayor = distancia;
                    }

                    if (distancia < menor) {
                        menor = distancia;
                    }

                    if (distancia >= 1 && distancia <= 200) {
                        System.out.println("Clasificacion: corta");
                        System.out.println("Situacion: recorrido corto");
                        corta++;

                    } else if (distancia > 200 && distancia <= 350) {
                        System.out.println("Clasificacion: media");
                        System.out.println("Situacion: recorrido considerable");
                        media++;

                    } else {
                        System.out.println("Clasificacion: larga");
                        System.out.println("Situacion: recorrido extenso");
                        larga++;
                    }
                }
                System.out.println("\nDistancia total del conductor " +i+ ": " +cant_distancia+ " kilometros");
            }

            promedio = (float) suma / total;

            int clasificacion = 0;

            if (promedio >= 1 && promedio <= 200) {
                clasificacion = 1;
            } else if (promedio > 200 && promedio <= 350) {
                clasificacion = 2;
            } else {
                clasificacion = 3;
            }

            switch (clasificacion) {

                case 1:
                    System.out.println("Clasificacion final: corta");
                    break;

                case 2:
                    System.out.println("Clasificacion final: media");
                    break;

                case 3:
                    System.out.println("Clasificacion final: larga");
                    break;
            }

            System.out.println("\nInforme Final:");
            System.out.println("Total procesado: " +total);
            System.out.println("Registros validos: " +validos);
            System.out.println("Registros rechazados: " +rechazados);
            System.out.println("Promedio general: " + promedio);
            System.out.println("Mayor valor: " +mayor+ " kilometros");
            System.out.println("Menor valor: " +menor+ " kilometros");

            System.out.println("\nClasificacion final de distancias:");
            System.out.println("Distancias cortas: " +corta);
            System.out.println("Distancias medias: " +media);
            System.out.println("Distancias largas: " +larga);

            System.out.print("\n¿Desea realizar otra operacion? (No = 0 / Si = 1): ");
            continuar = sc.nextInt();

        } while (continuar == 1);
        sc.close();
    }
}