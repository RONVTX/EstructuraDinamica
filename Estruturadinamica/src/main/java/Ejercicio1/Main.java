package Ejercicio1;

import java.util.Scanner;

public class Main  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pila pila = new Pila();

        System.out.println("INVERSIÓN DE TEXTO USANDO PILA");
        System.out.print("Ingrese un texto: ");
        String texto = sc.nextLine();

        for (int i = 0; i < texto.length(); i++) {
            pila.push(texto.charAt(i));
        }

        StringBuilder textoInvertido = new StringBuilder();
        while (!pila.isEmpty()) {
            textoInvertido.append(pila.pop());
        }

        System.out.println("Texto invertido: " + textoInvertido);
        sc.close();
    }
}

