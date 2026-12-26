package cat.paucasesnovescifp.exercicis.ex7;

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
            System.out.print("Nom d'usuari: ");
            String nomUsuari = keyboard.readLine();
            out.println(nomUsuari);

            while(true) {
                System.out.print("> ");
                out.println(keyboard.readLine());
                String response = in.readLine();
                if(response == null) {
                    System.out.println("Has guanyat");
                    break;
                }
                System.out.println(response);
                if(response.startsWith("PARTIDA_ACABADA")) {
                    break;
                }
            }
        } catch(IOException ex) {
            ex.printStackTrace();
        }
    }
}
