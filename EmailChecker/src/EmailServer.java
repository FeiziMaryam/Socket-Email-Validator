import java.io.*;
import java.net.*;

public class EmailServer {
    public static void main(String[] args) {
        int port = 5000;
        System.out.println("Server started. Waiting for a client to connect...");

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while (true) {
                try (Socket socket = serverSocket.accept();
                     BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                     PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)) {

                    System.out.println("Client connected.");

                    String email = reader.readLine();
                    System.out.println("Received email from client: " + email);

                    String response;
                    if (email != null && email.contains("@") && email.endsWith(".com")) {
                        response = "SUCCESS: Email format is valid.";
                    } else {
                        response = "ERROR: Invalid email format. It must contain '@' and end with '.com'.";
                    }

                    writer.println(response);
                    System.out.println("Response sent to client.");
                } catch (IOException e) {
                    System.out.println("Error processing client request: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}