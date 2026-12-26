package cat.paucasesnovescifp.exercicis.ex6;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;

public class Client {
    private static final String HOST = "127.0.0.1";
    private static final int PORT = 6000;
    public static void main(String[] args) {
        try(DatagramSocket socket = new DatagramSocket();
            BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in))) {
            socket.setSoTimeout(3000);
            InetAddress serverIP = InetAddress.getByName(HOST);
            System.out.print("Localidad: ");
            byte[] localidad = keyboard.readLine().toUpperCase().getBytes();
            DatagramPacket localidadPacket = new DatagramPacket(localidad, localidad.length, serverIP, PORT);
            socket.send(localidadPacket);

            byte[] result = new byte[256];
            DatagramPacket resultPacket = new DatagramPacket(result, result.length);
            socket.receive(resultPacket);
            String resultString = new String(resultPacket.getData(), 0, resultPacket.getLength());
            System.out.println(resultString);
        } catch (SocketTimeoutException ex) {
            System.out.println("Timeout");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
