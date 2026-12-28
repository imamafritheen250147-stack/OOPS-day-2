
import java.net.*;
import java.io.*;

public class Server {
    public static void main(String[] args) {
        try (ServerSocket server =
                new ServerSocket(5000)) {

            System.out.println("Server Waiting...");

            try (Socket socket = server.accept();
                 BufferedReader in = new BufferedReader(
                     new InputStreamReader(
                         socket.getInputStream()))) {

                String message = in.readLine();

                System.out.println("Received: " + message);
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
