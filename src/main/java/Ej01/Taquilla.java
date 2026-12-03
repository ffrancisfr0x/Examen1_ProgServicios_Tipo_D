package Ej01;

public class Taquilla {
    private int entradas = 20;

    public synchronized void comprarEntradas(String cliente, int cantidad) {
        if (cantidad > entradas) {
            System.out.println("Rechazo para " + cliente + "; pidió " + cantidad + " entradas, pero solo quedan " + entradas);
            return;
        }

        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor que 0");
            return;
        }

        entradas -= cantidad;
        System.out.println(cliente + " compró " +  cantidad + " entradas. Restantes: " + entradas);
    }
}
