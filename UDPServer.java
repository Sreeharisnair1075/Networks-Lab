import java.net.*;

public class UDPServer {
    public static void main(String[] args) throws Exception {

        DatagramSocket socket = new DatagramSocket(9876);
        System.out.println("Server Started...");

        byte[] data = new byte[1024];

        DatagramPacket receive = new DatagramPacket(data, data.length);
        socket.receive(receive);

        String sentence = new String(receive.getData(), 0, receive.getLength());

        System.out.println("Received: " + sentence);

        // Expand abbreviations
        sentence = sentence.replace("tbh", "to be honest");
        sentence = sentence.replace("ig", "I guess");
        sentence = sentence.replace("tbf", "to be fair");
        sentence = sentence.replace("atm", "at the moment");
        sentence = sentence.replace("irl", "in real life");
        sentence = sentence.replace("lol", "laughing out loud");
        sentence = sentence.replace("asap", "as soon as possible");
        sentence = sentence.replace("omg", "oh my God");
        sentence = sentence.replace("ttyl", "talk to you later");
        sentence = sentence.replace("idk", "I don't know");
        sentence = sentence.replace("nvm", "never mind");
        sentence = sentence.replace("idc", "I don't care");

        // Send translated sentence
        byte[] sendData = sentence.getBytes();

        DatagramPacket send = new DatagramPacket(
            sendData, sendData.length,
            receive.getAddress(), receive.getPort()
        );

        socket.send(send);

        System.out.println("Translation Sent.");

        socket.close();
    }
}
