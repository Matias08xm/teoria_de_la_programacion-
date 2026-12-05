package Ejercicios_u2;
import java.util.Scanner;

public class Ejercicio_659 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        int grupos = 0;
        boolean ejecutado = false; // Se declaran las variables fuera del do-while para conservar los datos en la Opcion 2
        int total_registros = 0;
        int total_rechazados = 0;
        int bajo = 0;
        int medio = 0;
        int alto = 0;
        int especiales = 0;
        float suma_general = 0.0f;
        float promedio_general = 0.0f;
        float mayor = 0.0f;
        float menor = 0.0f;
        float mejor_promedio = 0.0f;
        float peor_promedio = 0.0f;
        int mejor_grupo = 0;
        int peor_grupo = 0;

        do {
            System.out.println("\nSistema avanzado de Administración de una academia");
            System.out.println("1. Ejecutar evaluacion");
            System.out.println("2. Consultar resultados");
            System.out.println("3. Salir");
            System.out.print("\nSeleccione una opcion: ");
            
            while (!sc.hasNextInt()) {
                System.out.println("Por favor ingresar un numero entero.");
                sc.next();
                System.out.print("Seleccione una opcion: ");
            }
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    total_registros = 0;
                    total_rechazados = 0;
                    bajo = 0;
                    medio = 0;
                    alto = 0;
                    especiales = 0;
                    suma_general = 0.0f;
                    promedio_general = 0.0f;
                    mayor = 0.0f;
                    menor = 0.0f;
                    mejor_promedio = 0.0f;
                    peor_promedio = 0.0f;
                    mejor_grupo = 0;
                    peor_grupo = 0;
                    
                    System.out.print("\nIngrese la cantidad de grupos: ");

                    while (!sc.hasNextInt()) {
                        System.out.println("Error: ingrese un numero entero.");
                        sc.next();
                        System.out.print("Ingrese la cantidad de grupos: ");
                    }
                    grupos = sc.nextInt();
                    
                    while (grupos <= 0) {
                        System.out.println("Error: debe ingresar al menos un grupo o un numero positivo.");
                        System.out.print("Ingrese la cantidad de grupos: ");
                        grupos = sc.nextInt();
                    }

                    for (int i = 1; i <= grupos; i++) {
                        float suma_grupo = 0;
                        float promedio_grupo = 0;
                        int registros_grupo = 0;
                        System.out.println("\nGrupo " +i);

                        for (int j = 1; j <= 25; j++) {
                            float puntos = -1.0f;
                            System.out.print("Ingrese los puntos del registro " +j+ ": ");

                            while (puntos < 0 || puntos > 100) {
                                if (sc.hasNextFloat()) {
                                    puntos = sc.nextFloat();
                                } else {
                                    sc.next();
                                    puntos = -1.0f;
                                }
                                if (puntos < 0 || puntos > 100) {
                                    total_rechazados++;
                                    System.out.println("Error: los puntos deben estar entre 0 y 100.");
                                    System.out.print("Ingrese nuevamente los puntos: ");
                                }
                            }

                            suma_grupo += puntos;
                            suma_general += puntos; 
                            registros_grupo++;
                            total_registros++;

                            if (total_registros == 1) {
                                mayor = puntos;
                                menor = puntos;
                            } else {
                                if (puntos > mayor) {
                                    mayor = puntos;
                                }
                                if (puntos < menor) {
                                    menor = puntos;
                                }
                            }

                            if (puntos < 60) {
                                System.out.println("Clasificacion: bajo");
                                bajo++;
                            } else if (puntos >= 60 && puntos < 80) {
                                System.out.println("Clasificacion: Medio");
                                medio++;
                            } else {
                                System.out.println("Clasificacion: Alto");
                                alto++;
                            }

                            if (puntos == 0 || puntos == 100) {
                                especiales++;
                            }
                        }

                        promedio_grupo = suma_grupo / registros_grupo;

                        if (i == 1) {
                            mejor_promedio = promedio_grupo;
                            peor_promedio = promedio_grupo;
                            mejor_grupo = i;
                            peor_grupo = i;
                        } else {
                            if (promedio_grupo > mejor_promedio) {
                                mejor_promedio = promedio_grupo;
                                mejor_grupo = i;
                            }
                            if (promedio_grupo < peor_promedio) {
                                peor_promedio = promedio_grupo;
                                peor_grupo = i;
                            }
                        }

                        System.out.println("\nInforme del grupo " +i+ ":");
                        System.out.println("Total de registros: " + registros_grupo);
                        System.out.println("Suma de puntos: " + suma_grupo);
                        System.out.println("Promedio: " + promedio_grupo);
                        
                        if (promedio_grupo < 60) {
                            System.out.println("Rendimiento del grupo: bajo");
                        } else if (promedio_grupo >= 60 && promedio_grupo < 80) {
                            System.out.println("Rendimiento del grupo: medio");
                        } else {
                            System.out.println("Rendimiento del grupo: alto");
                        }
                    }

                    promedio_general = suma_general / total_registros;
                    ejecutado = true;
                    System.out.println("Se procesaron " +total_registros+ " registros.");
                    break;

                case 2:
                    if (ejecutado) {
                        System.out.println("\nInforme general:");
                        System.out.println("Cantidad de grupos: " +grupos);
                        System.out.println("Mejor grupo: " +mejor_grupo);
                        System.out.println("Peor grupo: " +peor_grupo);
                        System.out.println("Total de registros: " +total_registros);
                        System.out.println("Registros rechazados: " +total_rechazados);
                        System.out.println("\nResultados generales");
                        System.out.println("Suma total de puntos: " +suma_general); 
                        System.out.println("Promedio general: " +promedio_general); 
                        System.out.println("Puntuacion mayor: " +mayor);
                        System.out.println("Puntuacion menor: " +menor);
                        System.out.println("\nClasificaciones de los grupos");
                        System.out.println("Bajo: " +bajo);
                        System.out.println("Medio: " +medio);
                        System.out.println("Alto: " +alto);
                        System.out.println("\nCondiciones especiales (Valores extremos)");
                        System.out.println("Valores extremos: " +especiales);
                    } else{ 
                        System.out.println("\nDebe ejecutar por lo menos una vez la opcion 1");
                    }

                    break;
                case 3:
                    System.out.println("\nPrograma finalizado");
                    break;

                default:
                    System.out.println("\nError, ingrese una opcion valida");
            }
        } while (opcion != 3);
        sc.close();
    }
}