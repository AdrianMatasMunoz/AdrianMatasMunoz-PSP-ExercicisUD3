package cat.paucasesnovescifp.exercicis.ex2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class Server {
    private static final int PORT = 2222;

    public static void main(String[] args) {
        int intents = 0;
        final int num = new Random().nextInt(101);

        try(ServerSocket server = new ServerSocket(PORT);
            Socket client = server.accept();
            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
            while(true) {
                int clientNum;
                try {
                    clientNum = Integer.parseInt(in.readLine());
                    if(clientNum < 0 || clientNum > 100) {
                        out.println("Error: El nombre ha d'estar entre 0 i 100.");
                        continue;
                    }
                } catch(NumberFormatException ex) {
                    out.println("Error: No és un nombre.");
                    continue;
                }

                intents++;
                if(clientNum == num) {
                    out.println("ENCERTAT");
                    out.println("Total: "+intents+" intents.");
                    break;
                } else if(clientNum > num) {
                    out.println("MENOR");
                } else {
                    out.println("MAJOR");
                }
            }
        } catch(IOException ex) {
            ex.printStackTrace();
        }
    }
}
