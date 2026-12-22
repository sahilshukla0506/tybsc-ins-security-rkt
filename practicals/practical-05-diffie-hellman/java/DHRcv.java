import java.net.*;
import java.util.*;

public class DHRcv {
    DatagramSocket soc;
    int serverPort = 9999;
    Scanner sc;
    int y, g, p, r2;
    InetAddress clientAdd;
    int clientPort;
    byte[] inBuffer = new byte[500];
    byte[] outBuffer;

    public DHRcv() throws Exception {
        soc = new DatagramSocket(serverPort);
        System.out.println("BOB");
    }

    public void keyGen() {
        sc = new Scanner(System.in);
        System.out.print("Enter p = ");
        p = sc.nextInt();
        System.out.print("Enter g = ");
        g = sc.nextInt();
        System.out.print("Enter y (Bob secret) = ");
        y = sc.nextInt();
        r2 = (int) (Math.pow(g, y)) % p;
        System.out.println("R2 = " + r2);
    }

    public void receive() throws Exception {
        DatagramPacket revPac = new DatagramPacket(inBuffer, inBuffer.length);
        soc.receive(revPac);
        clientAdd = revPac.getAddress();
        clientPort = revPac.getPort();
        String msg = new String(revPac.getData(), 0, revPac.getLength());
        System.out.println("Message received: " + msg);
        int k2 = (int) (Math.pow(Integer.parseInt(msg), y)) % p;
        System.out.println("Shared Key k2 = " + k2);
    }

    public void send() throws Exception {
        String msg = String.valueOf(r2);
        outBuffer = msg.getBytes();
        DatagramPacket sendPac = new DatagramPacket(outBuffer, outBuffer.length, clientAdd, clientPort);
        soc.send(sendPac);
        System.out.println("Message sent: " + msg);
        soc.close();
        sc.close();
    }

    public static void main(String[] args) throws Exception {
        DHRcv dr = new DHRcv();
        dr.keyGen();
        dr.receive();
        dr.send();
    }
}
