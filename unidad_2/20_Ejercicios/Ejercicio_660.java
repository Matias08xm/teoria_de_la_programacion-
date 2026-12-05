package Ejercicios_u2;
import java.util.Scanner;

public class Ejercicio_660 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        int grupos = 0;
        boolean ejecutado = false;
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
            System.out.println("\nSistema avanzado de Distribucion logistica");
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
                        float suma_grupo = 0.0f;
                        float promedio_grupo = 0.0f;
                        int registros_grupo = 0;
                        System.out.println("\nGrupo " +i);

                        for (int j = 1; j <= 25; j++) {
                            float paquetes = -1.0f;
                            System.out.print("Ingrese los paquetes entregados del registro " +j+ ": ");

                            while (paquetes < 0 || paquetes > 500) {
                                if (sc.hasNextFloat()) {
                                    paquetes = sc.nextFloat();
                                } else {
                                    sc.next();
                                    paquetes = -1.0f;
                                }
                                if (paquetes < 0 || paquetes > 500) {
                                    total_rechazados++;
                                    System.out.println("Error: los paquetes deben estar entre 0 y 500.");
                                    System.out.print("Ingrese nuevamente los paquetes: ");
                                }
                            }

                            suma_grupo += paquetes;
                            suma_general += paquetes;
                            registros_grupo++;
                            total_registros++;

                            if (total_registros == 1) {
                                mayor = paquetes;
                                menor = paquetes;
                            } else {
                                if (paquetes > mayor) {
                                    mayor = paquetes;
                                }
                                if (paquetes < menor) {
                                    menor = paquetes;
                                }
                            }

                            if (paquetes < 200) {
                                System.out.println("Clasificacion: bajo");
                                bajo++;
                            } else if (paquetes >= 200 && paquetes < 350) {
                                System.out.println("Clasificacion: Medio");
                                medio++;
                            } else {
                                System.out.println("Clasificacion: Alto");
                                alto++;
                            }

                            if (paquetes == 0 || paquetes == 500) {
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
                        System.out.println("Total de registros: " +registros_grupo);
                        System.out.println("Suma de paquetes: " +suma_grupo);
                        System.out.println("Promedio: " +promedio_grupo);

                        if (promedio_grupo < 200) {
                            System.out.println("Rendimiento del grupo: bajo");
                        } else if (promedio_grupo >= 200 && promedio_grupo < 350) {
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
                        System.out.println("Suma total de paquetes: " +suma_general);
                        System.out.println("Promedio general: " +promedio_general);
                        System.out.println("Cantidad mayor de paquetes: " +mayor);
                        System.out.println("Cantidad menor de paquetes: " +menor);
                        System.out.println("\nClasificaciones de los grupos");
                        System.out.println("Bajo: " +bajo);
                        System.out.println("Medio: " +medio);
                        System.out.println("Alto: " +alto);
                        System.out.println("\nCondiciones especiales (Valores extremos)");
                        System.out.println("Valores extremos: " +especiales);
                    } else {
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