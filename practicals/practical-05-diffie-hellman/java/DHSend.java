import java.net.*;
import java.util.*;

public class DHSend {
    DatagramSocket soc;
    int serverPort = 9999;
    Scanner sc;
    int x, g, p, r1;
    byte[] inBuffer = new byte[500];
    byte[] outBuffer;

    public DHSend() throws Exception {
        soc = new DatagramSocket();
        InetAddress server = InetAddress.getLocalHost();
        soc.connect(server, serverPort);
        System.out.println("ALICE");
    }

    public void keyGen() {
        sc = new Scanner(System.in);
        System.out.print("Enter p = ");
        p = sc.nextInt();
        System.out.print("Enter g = ");
        g = sc.nextInt();
        System.out.print("Enter x (Alice secret) = ");
        x = sc.nextInt();
        r1 = (int) (Math.pow(g, x)) % p;
        System.out.println("R1 = " + r1);
    }

    public void send() throws Exception {
        String msg = String.valueOf(r1);
        outBuffer = msg.getBytes();
        DatagramPacket sendPac = new DatagramPacket(outBuffer, outBuffer.length, InetAddress.getLocalHost(), serverPort);
        soc.send(sendPac);
        System.out.println("Message sent: " + msg);
    }

    public void receive() throws Exception {
        DatagramPacket revPac = new DatagramPacket(inBuffer, inBuffer.length);
        soc.receive(revPac);
        String msg = new String(revPac.getData(), 0, revPac.getLength());
        System.out.println("Message received: " + msg);
        int k1 = (int) (Math.pow(Integer.parseInt(msg), x)) % p;
        System.out.println("Shared Key k1 = " + k1);
        soc.close();
        sc.close();
    }

    public static void main(String[] args) throws Exception {
        DHSend ds = new DHSend();
        ds.keyGen();
        ds.send();
        ds.receive();
    }
}
