package com.mycompany.servidorudp;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class ServidorUDP {
    public static void main(String[] args) {
        final int PUERTO = 5000;

        try {
            // Crear socket UDP en el puerto 5000
            DatagramSocket socket = new DatagramSocket(PUERTO);
            System.out.println("Servidor UDP escuchando en el puerto " + PUERTO + "...");

            byte[] buffer = new byte[1024];

            // Esperar mensajes del cliente
            while (true) {
                DatagramPacket paqueteEntrada = new DatagramPacket(buffer, buffer.length);
                socket.receive(paqueteEntrada);

                String mensaje = new String(paqueteEntrada.getData(), 0, paqueteEntrada.getLength());
                System.out.println("Cliente dice: " + mensaje);

                // Responder al cliente
                String respuesta = "Mensaje recibido: " + mensaje;
                byte[] bufferSalida = respuesta.getBytes();

                DatagramPacket paqueteSalida = new DatagramPacket(
                        bufferSalida,
                        bufferSalida.length,
                        paqueteEntrada.getAddress(),
                        paqueteEntrada.getPort()
                );
                socket.send(paqueteSalida);
            }
        } catch (Exception e) {
            System.out.println("Error en el servidor: " + e.getMessage());
        }
    }
}