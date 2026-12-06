import java.io.*;
import java.net.*;
import java.util.Scanner;

public class EmailClient {
    public static void main(String[] args) {
        String hostname = "127.0.0.1"; //"localhost"
        int port = 5000;

        try (Socket socket = new Socket(hostname, port);
             PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            System.out.println("Connected to the server.");

            System.out.print("Please enter your email address: ");
            Scanner inputScanner = new Scanner(System.in);
            String email = inputScanner.nextLine();

            writer.println(email);

            String response = reader.readLine();
            System.out.println("Server Response: " + response);

        } catch (UnknownHostException e) {
            System.out.println("Server not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("I/O error: " + e.getMessage());
        }
    }
}
