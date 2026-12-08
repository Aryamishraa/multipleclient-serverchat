
import java.io.*;
import java.net.*;

public class ChatServer {
    public static void main(String[] args) {
        int port = 5050;

        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("Server waiting for client...");

            try (Socket socket = server.accept()) {
                System.out.println("Client connected!");

                BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

                PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true);

                BufferedReader keyboard = new BufferedReader(
                    new InputStreamReader(System.in));

                Thread receive = new Thread(() -> {
                    try {
                        String msg;
                        while ((msg = input.readLine()) != null) {
                            System.out.println("\nPC2: " + msg);
                            System.out.print("You: ");
                        }
                    } catch (IOException e) {
                        System.out.println("Client disconnected.");
                    }
                });

                receive.start();

                String msg;
                while ((msg = keyboard.readLine()) != null) {
                    output.println(msg);
                }

            }

        } catch (Exception e) {
            System.out.println("Server Error: " + e.getMessage());
        }
    }
}
