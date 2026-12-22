import java.io.*;

public class RailFence {
    public static void main(String[] args) throws IOException {
        System.out.print("Enter plain text: ");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String t = br.readLine();
        StringBuilder lpt = new StringBuilder();
        StringBuilder rpt = new StringBuilder();

        // Encryption (2-rail)
        for (int i = 0; i < t.length(); i++) {
            if (i % 2 == 0)
                lpt.append(t.charAt(i));
            else
                rpt.append(t.charAt(i));
        }
        String ct = lpt.toString() + rpt.toString();
        System.out.println("Encrypted: " + ct);

        // Decryption
        int mid = (ct.length() + 1) / 2;
        String l = ct.substring(0, mid);
        String r = ct.substring(mid);
        StringBuilder pt = new StringBuilder();
        for (int i = 0; i < l.length(); i++) {
            pt.append(l.charAt(i));
            if (i < r.length()) {
                pt.append(r.charAt(i));
            }
        }
        System.out.println("Decrypted: " + pt);
    }
}
