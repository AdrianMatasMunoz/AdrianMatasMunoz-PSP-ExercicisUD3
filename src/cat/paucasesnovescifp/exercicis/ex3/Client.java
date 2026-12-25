package cat.paucasesnovescifp.exercicis.ex3;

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
            System.out.print("Carrer: ");
            String carrer = keyboard.readLine();
            System.out.print("Codi postal: ");
            String codiPostal = keyboard.readLine();
            System.out.print("Pais: ");
            String pais = keyboard.readLine();
            int casa;
            do {
                try {
                    System.out.print("Nombre casa: ");
                    casa = Integer.parseInt(keyboard.readLine());
                    if(casa <= 0) {
                        System.out.println("No pot ser negatiu.");
                    }
                } catch(NumberFormatException ex) {
                    System.out.println("No és un número.");
                    casa = -1;
                }
            } while(casa <= 0);

            out.println("{\"Carrer\":\""+carrer+"\",\"CodiPostal\":\""+codiPostal+"\",\"Pais\":\""+pais+"\",\"NombreCasa\":"+casa+"}");
            System.out.println(in.readLine());
        } catch(IOException ex) {
            ex.printStackTrace();
        }
    }
}
