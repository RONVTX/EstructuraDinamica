package Ejercicio3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pila pila = new Pila();
        Cola cola = new Cola();

        System.out.println("VERIFICADOR DE PALÍNDROMOS");
        System.out.print("Ingrese una palabra o frase: ");
        String texto = sc.nextLine();


        texto = texto.toLowerCase().replaceAll("\\s+", "");

        for (char c : texto.toCharArray()) {
            pila.push(c);
            cola.enqueue(c);
        }


        boolean esPalindromo = true;
        while (!pila.isEmpty() && !cola.isEmpty()) {
            if (pila.pop() != cola.dequeue()) {
                esPalindromo = false;
                break;
            }
        }

        if (esPalindromo) {
            System.out.println("La frase ES palíndroma.");
        } else {
            System.out.println("La frase NO es palíndroma.");
        }

        sc.close();
    }
}
