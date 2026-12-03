package Ej02;

public class RecepcionPedidos implements Runnable {
    private String pedido;
    private MostradorPedidos mostrador;

    public RecepcionPedidos(String pedido, MostradorPedidos mostrador) {
        this.pedido = pedido;
        this.mostrador = mostrador;
    }

    @Override
    public void run() {
        for (int i = 0; i < 6; i++) {
            String pedido = "Pedido-" + this.pedido + "-" + (i + 1);
            try {
                mostrador.recibirPedido(pedido);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
