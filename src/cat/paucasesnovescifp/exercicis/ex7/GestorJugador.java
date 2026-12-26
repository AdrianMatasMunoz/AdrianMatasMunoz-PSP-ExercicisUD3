package cat.paucasesnovescifp.exercicis.ex7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.SocketException;

public class GestorJugador implements Runnable {
    private final Socket socket;
    private final BufferedReader in;
    private final PrintWriter out;
    private String username;

    public GestorJugador(Socket socket) throws IOException {
        this.socket = socket;
        in = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
        out = new PrintWriter(this.socket.getOutputStream(), true);
    }

    public void send(String msg) {
        out.println(msg);
    }

    public String getUsername() {
        return username;
    }

    @Override
    public void run() {
        try(socket; in; out) {
            username = in.readLine();
            PartidaCompartida.instance.registerPlayer(this, username);

            while(!PartidaCompartida.instance.jocFinalitzat()) {
                try {
                    int num = Integer.parseInt(in.readLine());
                    PartidaCompartida.instance.provarNumero(username, num);
                } catch (NumberFormatException ex) {
                    out.println("Nombre no valid");
                }
            }
        } catch(SocketException ex) {
            PartidaCompartida.instance.removePlayer(username);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
