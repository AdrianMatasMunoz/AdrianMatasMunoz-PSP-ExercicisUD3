package cat.paucasesnovescifp.exercicis.ex6;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class Server {
    private final static int PORT = 6000;
    private final static Map<String, String> meteorologia = new HashMap<>();
    public static void main(String[] args) {
        meteorologia.put("BARCELONA", "SOL");
        meteorologia.put("GIRONA", "PLUJA");
        meteorologia.put("LLEIDA", "VENT");
        meteorologia.put("TARRAGONA", "TORMENTA");
        try(DatagramSocket socket = new DatagramSocket(PORT)) {
            byte[] msgBytes = new byte[256];
            DatagramPacket msgPacket = new DatagramPacket(msgBytes, msgBytes.length);
            socket.receive(msgPacket);
            String msg = new String(msgPacket.getData(), 0, msgPacket.getLength());

            String res = meteorologia.get(msg);
            if(res == null) {
                res = "N/A";
            }
            byte[] resByte = res.getBytes();
            DatagramPacket resPacket = new DatagramPacket(resByte, resByte.length, msgPacket.getAddress(), msgPacket.getPort());
            socket.send(resPacket);
        } catch(IOException ex) {
            ex.printStackTrace();
        }
    }
}
