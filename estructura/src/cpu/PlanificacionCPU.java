package cpu;

import java.util.Queue;
import java.util.concurrent.PriorityBlockingQueue;

class Proceso implements Comparable<Proceso> {
    String nombre;
    int prioridad;

    public Proceso(String nombre, int prioridad) {
        this.nombre = nombre;
        this.prioridad = prioridad;
    }

    @Override
    public int compareTo(Proceso otro) {
        return Integer.compare(otro.prioridad, this.prioridad);
    }

    @Override
    public String toString() {
        return nombre + " (Prioridad: " + prioridad + ")";
    }
}

public class PlanificacionCPU {
    public static void main(String[] args) {
        Queue<Proceso> cola = new PriorityBlockingQueue<>();

        cola.add(new Proceso("P1", 2));
        cola.add(new Proceso("P2", 5));
        cola.add(new Proceso("P3", 1));
        cola.add(new Proceso("P4", 3));

        System.out.println("=== Planificación de procesos (mayor prioridad primero) ===");

        while (!cola.isEmpty()) {
            Proceso actual = cola.poll();
            System.out.println("Ejecutando " + actual);
            try {
                Thread.sleep(1000); // simula tiempo de CPU
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("=== Todos los procesos han sido ejecutados ===");
    }
}
