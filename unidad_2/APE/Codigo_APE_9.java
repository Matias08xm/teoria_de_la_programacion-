package Practicas;

import java.util.Scanner;

public class Coordenadas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float x = 0.0f;
        float y = 0.0f;
        double r = 0.0;
        double angulo = 0.0;
        String coords_rectangulares = "";
        String aux = "";
        String norteSur = "";
        String esteOeste = "";

        while (true) {
            System.out.println("\nIngrese las coordenadas rectangulares (x;y) o escriba 'salir':");
             coords_rectangulares = sc.nextLine();

            if (coords_rectangulares.trim().equalsIgnoreCase("salir")) {
                 System.out.println("Programa finalizado.");
                 
                 break;
            }

            aux = "";

            for (int i = 0; i < coords_rectangulares.length(); i++) {
                 if (coords_rectangulares.charAt(i) == ';') {
                      x = Float.parseFloat(aux.trim());
                     aux = ""; 
                } else {
                        aux = aux + coords_rectangulares.charAt(i);
                }
            }

            y = Float.parseFloat(aux.trim());
            r = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));

            if (x == 0 && y == 0) {
                System.out.println("El vector está en el origen: (0; 0°)");
            } else {
                if (y == 0) {
                angulo = 90.0;
                } else {
                    double radianes = Math.atan(Math.abs(x) / Math.abs(y));
                    angulo = Math.toDegrees(radianes);
                }
                if (y >= 0) {
                    norteSur = "N";
                } else {
                    norteSur = "S";
                }
                if (x >= 0) {
                    esteOeste = "E";
                } else {
                    esteOeste = "O";
                }
            }

            System.out.println("Coordenada X: " + x);
            System.out.println("Coordenada Y: " + y);
            System.out.printf("Coordenada polar/geográfica: %.2f; %s %.2f° %s\n", r, norteSur, angulo, esteOeste);
        }
        sc.close();;
    }
}
