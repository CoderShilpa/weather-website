import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("server_ip", 5000); // Replace "server_ip" with the IP address of the server laptop
            System.out.println("Connected to server.");

            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in));

            // Read messages from the console and send to the server
            while (true) {
                System.out.print("You: ");
                String message = consoleReader.readLine();
                writer.println(message);
                if (message.equals("bye")) {
                    break;
                }
            }

            // Close connections
            reader.close();
            writer.close();
            consoleReader.close();
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}