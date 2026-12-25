package cat.paucasesnovescifp.exercicis.ex4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private static final int PORT = 2000;

    public static void main(String[] args) {
        try(ServerSocket server = new ServerSocket(PORT);
            Socket client = server.accept();
            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
            while(true) {
                String[] calculRaw = in.readLine().split("\\|");
                if(calculRaw.length != 3) {
                    out.println("Format no valid");
                    continue;
                }
                String op = calculRaw[0];
                double a, b;
                try {
                    a = Double.parseDouble(calculRaw[1]);
                    b = Double.parseDouble(calculRaw[2]);
                } catch(NumberFormatException ex) {
                    out.println("Un o tots dos dels nombres invalids");
                    continue;
                }

                switch (op) {
                    case "SUMA" -> out.println(a + b);
                    case "RESTA" -> out.println(a - b);
                    case "MULTIPLICACIO" -> out.println(a * b);
                    case "DIVISIO" -> {
                        if(b == 0) {
                            out.println("No es pot dividir per 0.");
                        }
                        out.println(a / b);
                    }
                    default -> out.println("Operació invalida");
                }
            }
        } catch(IOException ex) {
            ex.printStackTrace();
        }
    }
}
