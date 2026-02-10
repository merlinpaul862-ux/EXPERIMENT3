import java.io.*;
import java.net.*;

class SendDataTCP {
    public static void main(String[] args) throws IOException {
        // Connect to the server running on localhost, port 8888
        Socket socket = new Socket("localhost", 8888);
        System.out.println("Connected to server.");

        // Get output stream to send data
        BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // Get message from user
        System.out.print("Enter message: ");
        String message = br.readLine();

        // Send message to server
        out.write(message);
        out.newLine();  // Important to terminate line for readLine() on server side
        out.flush();

        System.out.println("Message sent to server.");

        // Close resources
        out.close();
        socket.close();
    }
}
