
import java.net.*;
import java.io.*;

public class MyServer {
    public static void main(String[] args) {

        try {
            ServerSocket server = new ServerSocket(5000);

            System.out.println("Server Waiting...");

            Socket socket = server.accept();

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream()));

            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true);

            String message = input.readLine();

            System.out.println("Client: " + message);

            output.println("Message Received");

            socket.close();
            server.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
