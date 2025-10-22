package Ejercicio4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pila pila = new Pila();

        System.out.println("CONVERSIÓN DE DECIMAL A BINARIO USANDO PILA");
        System.out.print("Ingrese un número entero positivo: ");
        int numero = sc.nextInt();

        if (numero < 0) {
            System.out.println("Error: El número debe ser positivo.");
            return;
        }

        if (numero == 0) {
            System.out.println("El número binario es: 0");
            return;
        }

        int n = numero;
        while (n > 0) {
            int resto = n % 2;
            pila.push(resto);
            n = n / 2;
        }

        System.out.print("El número binario es: ");
        while (!pila.isEmpty()) {
            System.out.print(pila.pop());
        }
        System.out.println();

        sc.close();
    }
}
