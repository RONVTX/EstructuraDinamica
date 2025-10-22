package Ejercicio1;

class Pila {
    private Nodo cima;

    public Pila() {
        this.cima = null;
    }

    public void push(char dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cima;
        cima = nuevo;
    }


    public char pop() {
        if (isEmpty()) {
            throw new RuntimeException("La pila está vacía");
        }
        char valor = cima.dato;
        cima = cima.siguiente;
        return valor;
    }

    public boolean isEmpty() {
        return cima == null;
    }
}