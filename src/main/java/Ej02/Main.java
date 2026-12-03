package Ej02;

public class Main {
    static void main(String[] args) {
        MostradorPedidos mostrador = new MostradorPedidos();

        RecepcionPedidos recepcionPedidos1 = new RecepcionPedidos("R1", mostrador);
        RecepcionPedidos recepcionPedidos2 = new RecepcionPedidos("R2", mostrador);
        OperarioAlmacen operarioAlmacen1 = new OperarioAlmacen("Operario-1", mostrador);
        OperarioAlmacen operarioAlmacen2 = new OperarioAlmacen("Operario-2", mostrador);
        OperarioAlmacen operarioAlmacen3 = new OperarioAlmacen("Operario-3", mostrador);

        Thread hilo1 = new Thread(recepcionPedidos1);
        Thread hilo2 = new Thread(recepcionPedidos2);
        Thread hilo3 = new Thread(operarioAlmacen1);
        Thread hilo4 = new Thread(operarioAlmacen2);
        Thread hilo5 = new Thread(operarioAlmacen3);

        hilo1.start();
        hilo2.start();
        hilo3.start();
        hilo4.start();
        hilo5.start();

        try {
            hilo1.join();
            hilo2.join();
            hilo3.join();
            hilo4.join();
            hilo5.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println("Todos los pedidos online han sido preparados");
    }
}
