package grafos;

class Nodo {
    String destino;
    Nodo siguiente;

    public Nodo(String destino) {
        this.destino = destino;
        this.siguiente = null;
    }
}

class Vertice {
    String nombre;
    Nodo listaAdyacencia;

    public Vertice(String nombre) {
        this.nombre = nombre;
        this.listaAdyacencia = null;
    }

    public void agregarArista(String destino) {
        Nodo nuevo = new Nodo(destino);
        nuevo.siguiente = listaAdyacencia;
        listaAdyacencia = nuevo;
    }

    public void mostrarAdyacentes() {
        System.out.print(nombre + " -> ");
        Nodo temp = listaAdyacencia;
        while (temp != null) {
            System.out.print(temp.destino + " -> ");
            temp = temp.siguiente;
        }
        System.out.println("NULL");
    }
}

public class GrafosManual {
    public static void main(String[] args) {
        Vertice A = new Vertice("A");
        Vertice B = new Vertice("B");
        Vertice C = new Vertice("C");

        A.agregarArista("B");
        A.agregarArista("C");
        B.agregarArista("C");

        A.mostrarAdyacentes();
        B.mostrarAdyacentes();
        C.mostrarAdyacentes();
    }
}

