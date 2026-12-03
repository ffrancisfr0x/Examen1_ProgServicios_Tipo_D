package Ej03;

import java.io.IOException;
import java.net.*;
import java.util.Scanner;

public class ClienteUDP {
    static void main(String[] args) throws SocketException {
        try (DatagramSocket socket = new DatagramSocket(); Scanner teclado = new Scanner(System.in)) {
            InetAddress inetAddress = InetAddress.getByName("localhost");
            System.out.println("Cliente de votación UDP (servidor " + inetAddress + ": " + ServidorUDP.PUERTO + ")");
            System.out.println("Opciones: JAVA | PYTHON | C++     (SALIR para terminar)");

            while (true){
                System.out.print("Voto: ");
                String voto = teclado.nextLine().trim();

                if (voto.equalsIgnoreCase("SALIR")) {
                    break;
                }
                if (voto.isEmpty()){
                    continue;
                }

                byte[] datos = voto.getBytes();
                DatagramPacket envio =  new DatagramPacket(datos, datos.length, inetAddress, ServidorUDP.PUERTO);
                socket.send(envio);

                byte[] buffer = new byte[1024];
                DatagramPacket recibido = new DatagramPacket(buffer, buffer.length);
                socket.receive(recibido);
                String datosRecibido = new String(recibido.getData(), 0, recibido.getLength());

                System.out.println("Servidor -> " + datosRecibido);
            }
        } catch (UnknownHostException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
