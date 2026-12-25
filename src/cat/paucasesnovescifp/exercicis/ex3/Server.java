package cat.paucasesnovescifp.exercicis.ex3;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;

public class Server {
    private static final int PORT = 2222;

    public static void main(String[] args) {
        try(ServerSocket server = new ServerSocket(PORT);
            Socket client = server.accept();
            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
            String json = in.readLine();
            File jsonFile = new File("./direcciones.txt");
            jsonFile.createNewFile();
            Files.writeString(jsonFile.toPath(), json);
            out.println("OK");
        } catch(IOException ex) {
            ex.printStackTrace();
        }
    }
}
