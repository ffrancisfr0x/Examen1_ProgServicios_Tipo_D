package Ej02;

import java.util.LinkedList;

public class MostradorPedidos {
    private final LinkedList<String> pedidos = new LinkedList<>();
    private static final int TAMANIO_MAX = 3;
    private int recibidos;
    private static final int RECIBIDOS_MAX = 12;

    public synchronized void recibirPedido(String pedido) throws InterruptedException {
        while (pedidos.size() >= TAMANIO_MAX) {
            wait();
        }
        pedidos.addLast(pedido);
        recibidos++;
        System.out.println("[RECEPCION] Entra " + pedido + " | Mostrador:" + pedidos.size() + "/" + TAMANIO_MAX + " (Recibidos: " + recibidos + "/" + RECIBIDOS_MAX + ")");
        notifyAll();
    }

    public synchronized String prepararPedido(String operario) throws InterruptedException {
        while (pedidos.isEmpty() && recibidos < RECIBIDOS_MAX) {
            wait();
        }
        if (pedidos.isEmpty()) {
            return null;
        }
        String pedido = pedidos.removeFirst();
        System.out.println("[" + operario + "]" + " Recoge " + pedido + " | Mostrador: " + pedidos.size() + "/" + TAMANIO_MAX);
        notifyAll();
        return pedido;
    }

    public synchronized int getRecibidos() {
        return recibidos;
    }
}
