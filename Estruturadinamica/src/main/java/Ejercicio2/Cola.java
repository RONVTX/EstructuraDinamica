package Ejercicio2;

class Cola {
    private Nodo frente;
    private Nodo fin;

    public Cola() {
        this.frente = null;
        this.fin = null;
    }

    public void enqueue(String nombre) {
        Nodo nuevo = new Nodo(nombre);
        if (isEmpty()) {
            frente = fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
    }

    public String dequeue() {
        if (isEmpty()) {
            return null;
        }
        String nombre = frente.nombre;
        frente = frente.siguiente;
        if (frente == null) {
            fin = null; // Si se vacía la cola
        }
        return nombre;
    }

    public boolean isEmpty() {
        return frente == null;
    }

    public void mostrarCola() {
        if (isEmpty()) {
            System.out.println("La cola está vacía.");
            return;
        }
        System.out.println("Clientes en espera:");
        Nodo aux = frente;
        while (aux != null) {
            System.out.println("- " + aux.nombre);
            aux = aux.siguiente;
        }
    }
}