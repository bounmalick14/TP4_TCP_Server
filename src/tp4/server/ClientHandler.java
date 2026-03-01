package tp4.server;

import java.io.*;
import java.net.Socket;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class ClientHandler implements Runnable {

    private final Socket socket;
    private final String clientIp;

    // Format simple pour l'affichage de l'heure (optionnel)
    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public ClientHandler(Socket socket) {
        this.socket = socket;
        this.clientIp = socket.getInetAddress().getHostAddress();
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();

        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()), true)
        ) {
            String msg;

            // Lire les messages envoyés via Telnet (ligne par ligne)
            while ((msg = in.readLine()) != null) {
                msg = msg.trim();

                // ===== Tâche 3 : Affichage et journalisation =====
                System.out.println("Client connecté : " + clientIp);
                System.out.println("Thread " + threadName + " traite le client");
                System.out.println("Message reçu : " + msg);

                // ===== Tâche 2 : Réponses selon les règles demandées =====
                if (msg.equalsIgnoreCase("hello")) {
                    out.println("Bonjour client !");
                } else if (msg.equalsIgnoreCase("time")) {
                    out.println("Date et heure actuelles : " + LocalDateTime.now().format(FMT));
                } else if (msg.equalsIgnoreCase("bye")) {
                    out.println("Connexion fermée");
                    // Fermer uniquement cette connexion client
                    break;
                } else {
                    out.println("Message reçu : " + msg);
                }
            }

        } catch (IOException e) {
            System.err.println("Erreur avec le client " + clientIp + " : " + e.getMessage());
        } finally {
            try { socket.close(); } catch (IOException ignored) {}
        }
    }
}