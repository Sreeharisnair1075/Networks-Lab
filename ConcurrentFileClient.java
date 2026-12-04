import java.io.*;
import java.net.*;
import java.util.*;

public class FileClient {

    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream()));

        PrintWriter out = new PrintWriter(
            socket.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        // Enter filename
        System.out.print("Enter filename: ");
        String fileName = sc.nextLine();

        // Send filename to server
        out.println(fileName);

        // Receive file contents
        System.out.println("\n--- Response from Server ---");

        String response;

        while ((response = in.readLine()) != null) {
            if (response.equals("EOF"))
                break;

            System.out.println(response);
        }

        socket.close();
        sc.close();
    }
}
