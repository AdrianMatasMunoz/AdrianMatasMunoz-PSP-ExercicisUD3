package cat.paucasesnovescifp.exercicis.ex1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private static final int PORT = 2222;

    public static void main(String[] args) {
        try(ServerSocket server = new ServerSocket(PORT);
            Socket client = server.accept();
            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
            String msg;
            while(!(msg = in.readLine().toUpperCase()).equals("ADEU")) {
                System.out.println(msg);
                out.println(msg);
            }
            System.out.println("ADEU");
            out.println(msg);
        } catch(IOException ex) {
            ex.printStackTrace();
        }
    }
}
