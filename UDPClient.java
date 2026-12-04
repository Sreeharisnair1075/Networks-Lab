import java.net.*;
import java.util.Scanner;

public class UDPClient {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        DatagramSocket socket = new DatagramSocket();

        InetAddress ip = InetAddress.getByName("localhost");

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        // Send sentence to server
        byte[] data = sentence.getBytes();

        DatagramPacket send = new DatagramPacket(
            data, data.length, ip, 9876
        );

        socket.send(send);

        // Receive translated sentence
        byte[] receiveData = new byte[1024];

        DatagramPacket receive = new DatagramPacket(
            receiveData, receiveData.length
        );

        socket.receive(receive);

        String translated = new String(
            receive.getData(), 0, receive.getLength()
        );

        System.out.println("\nTranslated Sentence:");
        System.out.println(translated);

        socket.close();
        sc.close();
    }
}
