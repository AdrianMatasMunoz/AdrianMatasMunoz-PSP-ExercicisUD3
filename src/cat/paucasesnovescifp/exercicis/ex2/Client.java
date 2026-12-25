package cat.paucasesnovescifp.exercicis.ex2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    private static final String HOST = "127.0.0.1";
    private static final int PORT = 2222;

    public static void main(String[] args) {
        try(Socket socket = new Socket(HOST, PORT);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in))) {
            boolean win = false;
            while(!win) {
                System.out.print("NUM> ");
                out.println(keyboard.readLine());
                String res = in.readLine();
                System.out.println(res);
                if (res.equals("ENCERTAT")) {
                    // Imprimeix els intents
                    System.out.println(in.readLine());
                    win = true;
                }
            }
        } catch(IOException ex) {
            ex.printStackTrace();
        }
    }
}
