package Ejercicio4;


class Pila {
    private Nodo cima;

    public Pila() {
        cima = null;
    }

    public void push(int dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cima;
        cima = nuevo;
    }
    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("La pila está vacía");
        }
        int valor = cima.dato;
        cima = cima.siguiente;
        return valor;
    }

    public boolean isEmpty() {
        return cima == null;
    }
}
