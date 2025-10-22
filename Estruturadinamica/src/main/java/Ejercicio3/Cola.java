package Ejercicio3;


class Cola {
    private Nodo frente;
    private Nodo fin;

    public Cola() {
        frente = fin = null;
    }

    public void enqueue(char dato) {
        Nodo nuevo = new Nodo(dato);
        if (isEmpty()) {
            frente = fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
    }

    public char dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("La cola está vacía");
        }
        char valor = frente.dato;
        frente = frente.siguiente;
        if (frente == null) fin = null;
        return valor;
    }

    public boolean isEmpty() {
        return frente == null;
    }
}
