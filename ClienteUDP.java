import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class ClienteUDP {
    public static void main(String[] args) {
        final String SERVIDOR = "localhost"; // Dirección del servidor
        final int PUERTO = 5000;

        try {
            DatagramSocket socket = new DatagramSocket();
            InetAddress direccionServidor = InetAddress.getByName(SERVIDOR);

            Scanner sc = new Scanner(System.in);
            String mensaje;

            do {
                System.out.print("Escribe un mensaje (o 'salir' para terminar): ");
                mensaje = sc.nextLine();

                byte[] bufferSalida = mensaje.getBytes();

                // Enviar datagrama al servidor
                DatagramPacket paqueteSalida = new DatagramPacket(
                        bufferSalida,
                        bufferSalida.length,
                        direccionServidor,
                        PUERTO
                );
                socket.send(paqueteSalida);

                // Recibir respuesta del servidor
                byte[] bufferEntrada = new byte[1024];
                DatagramPacket paqueteEntrada = new DatagramPacket(bufferEntrada, bufferEntrada.length);
                socket.receive(paqueteEntrada);

                String respuesta = new String(paqueteEntrada.getData(), 0, paqueteEntrada.getLength());
                System.out.println("Servidor responde: " + respuesta);

            } while (!mensaje.equalsIgnoreCase("salir"));

            socket.close();
            System.out.println("Cliente cerrado.");
        } catch (Exception e) {
            System.out.println("Error en el cliente: " + e.getMessage());
        }
    }
}