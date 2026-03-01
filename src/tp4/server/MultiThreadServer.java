package tp4.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//Tache1: Creation du server principal
public class MultiThreadServer {

    private static final int PORT = 5000;

    public static void main(String[] args) {
        // ===== Tâche 1.2 : Creation d'un ExecutorService pool fixe de 5 threads =====
        ExecutorService executor = Executors.newFixedThreadPool(5);

        // Optionnel : arrêt propre si tu fais Ctrl+C
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("Arrêt du serveur...");
            executor.shutdownNow();
        }));

        // ===== Tâche 1.1 : Ouvrir ServerSocket sur 5000 =====
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Serveur démarré, écoute sur le port " + PORT);

            // ===== Tâche 1.3 : Attend les connections dans une boucle infinie =====
            while (true) {
                Socket clientSocket = serverSocket.accept();

                // ===== Tâche 1.4 : afficher IP du client =====
                String clientIp = clientSocket.getInetAddress().getHostAddress();
                System.out.println("Client connecté : " + clientIp);

                // ===== Tâche 1.4 : soumettre la gestion du client au pool de thread =====
                executor.submit(() -> new ClientHandler(clientSocket).run());
                // Variante aussi correcte (sans lambda) :
                // executor.submit(new ClientHandler(clientSocket));
            }

        } catch (IOException e) {
            System.err.println("Erreur serveur : " + e.getMessage());
        }
    }
}
