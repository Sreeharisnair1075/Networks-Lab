import java.io.*;
import java.net.*;
import java.util.*;

public class ChatClient {

    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream()));

        PrintWriter out = new PrintWriter(
            socket.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        out.println(name);

        // Thread to receive messages
        Thread t = new Thread(() -> {
            try {
                String msg;
                while ((msg = in.readLine()) != null)
                    System.out.println(msg);
            } catch (Exception e) {
                System.out.println("Disconnected from server.");
            }
        });

        t.start();

        // Send messages
        while (true) {
            String msg = sc.nextLine();
            out.println(msg);
        }
    }
}
