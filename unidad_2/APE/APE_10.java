package Ejm;

import java.util.Scanner;

public class APE_10 {
    public static void main(String[] args){  
        Scanner sc = new Scanner(System.in);
        float CAFE = 1.50f;
        float SANDWICH = 2.50f;
        float JUGO_NATURAL = 2.00f;
        int cantidad_clientes = 0;
        String nombre ="";
        int tipo_producto = 0;
        int cantidad_producto = 0;
        float valor_pagar = 0.0f;
        float ventas_dia = 0.0f;
        int otro_producto = 0;

        System.out.println("Menu:");
        System.out.println("1. Café: 1.50");
        System.out.println("2. Sandwich: 2.50");
        System.out.println("3. Jugo natural: 2.00");

    
        System.out.println("\nIngrese la cantidad de clientes del día: ");
        cantidad_clientes = sc.nextInt();
        

        for(int i = 1; i <= cantidad_clientes; i++){
            float suma = 0.0f;
            
            System.out.println("Cliente "+i);
            System.out.print("Ingrese su nombre: ");
            nombre = sc.next();

            do {
                
                System.out.print("Ingrese el producto que desea comprar: ");
                tipo_producto = sc.nextInt();

                while (tipo_producto != 1 && tipo_producto != 2 && tipo_producto != 3) {
                    System.out.println("Error, ingrese un valor válido.");
                    System.out.print("Ingrese el producto que desea comprar: ");
                    tipo_producto = sc.nextInt();
                }

                System.out.print("Ingrese la cantidad de productos: ");
                cantidad_producto = sc.nextInt();

                switch (tipo_producto) {

                    case 1:
                        valor_pagar = CAFE * cantidad_producto;
                        break;

                    case 2:
                        valor_pagar = SANDWICH * cantidad_producto;
                        break;

                    case 3:
                        valor_pagar = JUGO_NATURAL * cantidad_producto;
                        break;
                    
                    default:
                        System.out.println("Error, ingrese un valor válido.");
                        break;
                }

                suma = suma + valor_pagar;

                System.out.println("Cantidad a pagar: "+valor_pagar);
                System.out.print("Desea ingresar otro producto? ( 1 = Si / 0 = No): ");
                otro_producto = sc.nextInt();

            } while (otro_producto == 1);

            ventas_dia = ventas_dia + suma;

            System.out.println("Nombre del cliente: "+nombre);
            System.out.println("Cantidad a pagar: "+suma);
        }
        System.out.println("\nVentas del día: $"+ventas_dia);
        sc.close();;
    }
}
