package Ej03;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.HashMap;
import java.util.Map;

public class ServidorUDP {
    public static int PUERTO = 7300;

    static void main(String[] args) throws SocketException {
        try (DatagramSocket datagramSocket = new DatagramSocket(ServidorUDP.PUERTO)) {
            Map<String, Integer> votos = new HashMap<>();

            votos.put("JAVA", 0);
            votos.put("PYTHON", 0);
            votos.put("C++", 0);

            System.out.println("Servidor UDP en el puerto " + PUERTO);
            byte[] buffer = new byte[1024];

            while (true) {
                DatagramPacket recibo = new DatagramPacket(buffer, buffer.length);
                datagramSocket.receive(recibo);
                InetAddress inetAddress = recibo.getAddress();
                String msg = new String(recibo.getData(), 0, recibo.getLength());

                System.out.println("Recibido de " + inetAddress + ":" + recibo.getPort() + " -> " + msg);

                String mensaje = "";

                switch (msg.toUpperCase()) {
                    case "JAVA" -> {
                        votos.put("JAVA", votos.getOrDefault("JAVA", 0) + 1);
                    }
                    case "PYTHON" -> {
                        votos.put("PYTHON", votos.getOrDefault("PYTHON", 0) + 1);
                    }
                    case "C++" -> {
                        votos.put("C++", votos.getOrDefault("C++", 0) + 1);
                    }
                    default -> {
                        mensaje = "VOTO NULO";
                    }
                }

                if (!mensaje.equals("VOTO NULO")) {
                    mensaje = "Voto registrado. Totales -> JAVA:" + votos.get("JAVA") + " PYTHON:" + votos.get("PYTHON") + " C++:" + votos.get("C++");
                }

                byte[] bytes = mensaje.getBytes("UTF-8");
                DatagramPacket envio = new DatagramPacket(bytes, bytes.length, inetAddress, recibo.getPort());
                datagramSocket.send(envio);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
