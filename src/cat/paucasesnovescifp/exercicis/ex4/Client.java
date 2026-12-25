package cat.paucasesnovescifp.exercicis.ex4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    private static final String HOST = "127.0.0.1";
    private static final int PORT = 2000;

    public static void main(String[] args) {
        try(Socket socket = new Socket(HOST, PORT);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in))) {
            while(true) {
                System.out.print("Operació: ");
                String op = keyboard.readLine();
                System.out.print("Nombre A: ");
                String a = keyboard.readLine();
                System.out.print("Nombre B: ");
                String b = keyboard.readLine();
                out.println(op.toUpperCase() + '|' + a + "|" + b);
                System.out.println(in.readLine());
            }
        } catch(IOException ex) {
            ex.printStackTrace();
        }
    }
}
