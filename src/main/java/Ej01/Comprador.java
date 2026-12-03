package Ej01;

import java.util.Random;

public class Comprador implements Runnable {
    private String nombre;
    private Taquilla taquilla;

    public Comprador(String nombre, Taquilla taquilla) {
        this.nombre = nombre;
        this.taquilla = taquilla;
    }

    @Override
    public void run() {
        Random rand = new Random();
        int entradas = rand.nextInt(4) + 2;
        taquilla.comprarEntradas(nombre, entradas);
    }
}
