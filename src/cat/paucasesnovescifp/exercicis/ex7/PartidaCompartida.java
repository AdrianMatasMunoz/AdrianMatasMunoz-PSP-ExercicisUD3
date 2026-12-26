package cat.paucasesnovescifp.exercicis.ex7;

import java.io.IOException;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class PartidaCompartida {
    public static final PartidaCompartida instance = new PartidaCompartida();

    private final Map<String, GestorJugador> playerList;
    private final int numeroSecret;
    private final AtomicBoolean partidaAcabada = new AtomicBoolean(false);
    private String guanyador;

    private PartidaCompartida() {
        playerList = new HashMap<>();
        numeroSecret = new Random().nextInt(101);
    }

    public boolean jocFinalitzat() {
        return partidaAcabada.get();
    }

    public synchronized void registerPlayer(GestorJugador playerSocket, String username) {
        if(!playerList.containsKey(username)) {
            playerList.put(username, playerSocket);
        }
    }

    public synchronized void removePlayer(String username) {
        playerList.remove(username);
    }

    public synchronized void provarNumero(String nomJugador, int numero) throws IOException {
        GestorJugador gestorJugador = playerList.get(nomJugador);
        if(gestorJugador == null || partidaAcabada.get()) return;

        if(numero == numeroSecret) {
            partidaAcabada.set(true);
            guanyador = nomJugador;
            for(GestorJugador jugador : playerList.values()) {
                jugador.send("PARTIDA_ACABADA|El guanyador ha estat "+nomJugador);
                removePlayer(jugador.getUsername());
            }
            Server.shutdown();
        } else if(numero < numeroSecret) {
            gestorJugador.send("MAJOR");
        } else {
            gestorJugador.send("MENOR");
        }
    }
}
