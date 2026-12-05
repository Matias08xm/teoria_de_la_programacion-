package Ejercicios_u2;
import java.util.Scanner;

public class Ejercicio_209 {
    public static void main(String[] args){  

        Scanner sc = new Scanner(System.in);
        int participantes = 0, nivel = 0, continuar = 0;
        float promedio = 0.0f;

        do {
            System.out.print("Ingrese la cantidad de participantes: ");
            participantes = sc.nextInt();

            int total = 0;
            int validos = 0;
            int rechazados = 0;
            int suma = 0;
            int mayor = 0;
            int menor = 100;
            int bajo = 0;
            int medio = 0;
            int alto = 0;

            for (int i = 1; i <= participantes; i++) {
                int puntos = 0;

                System.out.println("\nParticipante " +i);

                for (int j = 1; j <= 25; j++) {

                    System.out.println("Registro " +j);
                    System.out.println("Ingrese el nivel alcanzado: ");
                    nivel = sc.nextInt();

                    while (nivel < 0 || nivel > 100) {

                        System.out.println("Dato invalido, por favor ingrese un valor entre 0 y 100");
                        rechazados++;

                        System.out.print("Ingrese nuevamente el nivel: ");
                        nivel = sc.nextInt();
                    }
                    validos++;
                    total++;
                    suma = suma + nivel;
                    puntos = puntos + nivel;

                    if (nivel > mayor) {
                        mayor = nivel;
                    }
                    if (nivel < menor) {
                        menor = nivel;
                    }

                    if (nivel <= 50) {
                        System.out.println("Clasificacion: baja");
                        bajo++;
                    } else if (nivel > 50 && nivel <= 80) {
                        System.out.println("Clasificacion: medio");
                        medio++;
                    } else {
                        System.out.println("Clasificacion: alto");
                        alto++;                  
                    }
                }

                System.out.println("\nTotal de puntos alcanzados del participante " +i+ ": "+ puntos);
            }
            promedio = (float) suma / total;

            int clasificacion = 0;

            if (promedio <= 50) {
                clasificacion = 1;
            } else if (promedio > 50 && promedio <= 80) {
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
            System.out.println("Total de niveles procesados: " +total);
            System.out.println("Registros validos: " +validos);
            System.out.println("Registros rechazados: " +rechazados);
            System.out.println("Promedio: " +promedio);
            System.out.println("Mayor valor: " +mayor);
            System.out.println("Menor valor: " +menor);

            System.out.println("\nClasificacion de registros:");
            System.out.println("Bajo: " +bajo);
            System.out.println("Medio: " +medio);
            System.out.println("Alto: " +alto);

            System.out.print("\n¿Desea realizar otra operacion? (No = 0 / Si = 1): ");
            continuar = sc.nextInt();

        } while (continuar == 1);
        sc.close();
    }
}
