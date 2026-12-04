import java.io.*;
import java.net.*;

public class ConcurrentFileServer {

    public static void main(String[] args) throws Exception {

        ServerSocket server = new ServerSocket(5000);
        long pid = ProcessHandle.current().pid();

        System.out.println("File Server Started...");
        System.out.println("Server PID: " + pid);

        while (true) {
            Socket socket = server.accept();
            System.out.println("New client connected");

            new Thread(() -> {
                try {
                    BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                    PrintWriter out = new PrintWriter(
                        socket.getOutputStream(), true);

                    // Receive filename
                    String fileName = in.readLine();

                    System.out.println("Requested file: " + fileName);

                    out.println("Server PID: " + pid);
                    out.println("Thread ID: " + Thread.currentThread().getId());

                    File file = new File(fileName);

                    // Check if file exists
                    if (file.exists() && file.isFile()) {

                        out.println("--- FILE FOUND ---");

                        BufferedReader fr = new BufferedReader(
                            new FileReader(file));

                        String line;

                        while ((line = fr.readLine()) != null)
                            out.println(line);

                        fr.close();

                    } else {
                        out.println("File does not exist on server.");
                    }

                    out.println("EOF");

                    socket.close();

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }
}
