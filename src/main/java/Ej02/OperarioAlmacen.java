package Ej02;

import java.util.Random;

public class OperarioAlmacen implements Runnable {
    private String nombre;
    private MostradorPedidos mostrador;

    public OperarioAlmacen(String nombre, MostradorPedidos mostrador) {
        this.nombre = nombre;
        this.mostrador = mostrador;
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            Random r = new Random();
            int espera = r.nextInt(201) + 250;

            try {
                Thread.sleep(espera);
                if (mostrador.prepararPedido(nombre) == null) {
                    return;
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
