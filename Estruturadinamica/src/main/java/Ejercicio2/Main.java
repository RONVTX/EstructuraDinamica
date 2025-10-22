package Ejercicio2;

import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cola cola = new Cola();
        int opcion;

        do {
            System.out.println("\nGESTIÓN DE COLA DE CLIENTES");
            System.out.println("1) Llegada de cliente");
            System.out.println("2) Atender cliente");
            System.out.println("3) Mostrar cola");
            System.out.println("4) Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el nombre del cliente: ");
                    String nombre = sc.nextLine();
                    cola.enqueue(nombre);
                    System.out.println("Cliente agregado a la cola.");
                    break;
                case 2:
                    String atendido = cola.dequeue();
                    if (atendido != null) {
                        System.out.println("Atendiendo a: " + atendido);
                    } else {
                        System.out.println("No hay clientes en la cola.");
                    }
                    break;
                case 3:
                    cola.mostrarCola();
                    break;
                case 4:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }

        } while (opcion != 4);

        sc.close();
    }
}