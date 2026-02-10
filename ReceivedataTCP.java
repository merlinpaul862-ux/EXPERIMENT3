import java.io.*;
import java.net.*;

class ReceiveDataTCP {
    public static void main(String[] args) throws IOException {
        // Create a server socket listening on port 8888
        ServerSocket serverSocket = new ServerSocket(8888);
        System.out.println("Server started. Waiting for client...");

        // Wait for a client connection
        Socket socket = serverSocket.accept();
        System.out.println("Client connected!");

        // Get input stream to receive data from the client
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        // Read message from client
        String message = in.readLine();
        System.out.println("Received from client: " + message);

        // Close resources
        in.close();
        socket.close();
        serverSocket.close();
    }
}
