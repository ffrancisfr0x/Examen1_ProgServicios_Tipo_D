package Ej01;

public class Main {
    public static void main(String[] args) {
        Taquilla taquilla = new Taquilla();
        Comprador comprador1 = new Comprador("Comprador-1", taquilla);
        Comprador comprador2 = new Comprador("Comprador-2", taquilla);
        Comprador comprador3 = new Comprador("Comprador-3", taquilla);
        Comprador comprador4 = new Comprador("Comprador-4", taquilla);
        Comprador comprador5 = new Comprador("Comprador-5", taquilla);
        Comprador comprador6 = new Comprador("Comprador-6", taquilla);

        Thread thread1 = new Thread(comprador1);
        Thread thread2 = new Thread(comprador2);
        Thread thread3 = new Thread(comprador3);
        Thread thread4 = new Thread(comprador4);
        Thread thread5 = new Thread(comprador5);
        Thread thread6 = new Thread(comprador6);

        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
        thread5.start();
        thread6.start();

        try {
            thread1.join();
            thread2.join();
            thread3.join();
            thread4.join();
            thread5.join();
            thread6.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        }

        System.out.println("Proceso de venta finalizado");
    }
}
