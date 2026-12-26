package cat.paucasesnovescifp.exercicis.ex7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {
    private static final int PORT = 2222;
    private static ServerSocket server;
    private static ExecutorService clientPool;

    public static void shutdown() throws IOException {
        server.close();
        clientPool.shutdown();
    }

    public static void main(String[] args) {
        try {
            server = new ServerSocket(PORT);
            clientPool = Executors.newCachedThreadPool();
            while (true) {
                clientPool.submit(new GestorJugador(server.accept()));
            }
        } catch(SocketException ex) {
            System.out.println("Partida finalitzada");
        } catch(IOException ex) {
            ex.printStackTrace();
        }
    }
}
