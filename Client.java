import java.io.*;
import java.net.*;
import java.util.*;

public class Client {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        System.out.print("Enter matrix order: ");
        int n = sc.nextInt();

        int[][] a = new int[n][n];

        // Generate random matrix
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                a[i][j] = r.nextInt(50) + 1;

        // Randomly select matrix type
        int type = r.nextInt(4);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (type == 0 && i > j)
                    a[i][j] = 0;          // Upper

                else if (type == 1 && i < j)
                    a[i][j] = 0;          // Lower

                else if (type == 2 && i != j)
                    a[i][j] = 0;          // Diagonal
            }
        }

        System.out.println("Generated Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++)
                System.out.print(a[i][j] + " ");
            System.out.println();
        }

        Socket s = new Socket("localhost", 9002);

        ObjectOutputStream out = new ObjectOutputStream(s.getOutputStream());

        out.writeInt(n);
        out.writeObject(a);
        out.flush();

        DataInputStream in = new DataInputStream(s.getInputStream());

        String result = in.readUTF();

        System.out.println("Matrix Type: " + result);

        s.close();
        sc.close();
    }
}
