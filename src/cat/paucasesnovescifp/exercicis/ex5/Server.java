package cat.paucasesnovescifp.exercicis.ex5;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Path;

public class Server {
    private static final int PORT = 1500;

    public static void main(String[] args) {
        try(ServerSocket server = new ServerSocket(PORT);
            Socket client = server.accept();
            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
            String path = in.readLine();
            File file = new File(path);
            if(file.exists()) {
                try(BufferedReader reader = new BufferedReader(new FileReader(file))) {
                    String line;
                    while((line = reader.readLine()) != null) {
                        out.println(line);
                    }
                }
            } else {
                out.println("ERROR|Fitxer no trobat");
            }
        } catch(IOException ex) {
            ex.printStackTrace();
        }
    }
}
