import java.io.*;

public class CaesarCipher {
    public static void main(String[] args) throws IOException {
        System.out.println("Caesar Cipher");
        System.out.print("Enter the text: ");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s1 = br.readLine();
        char[] c = s1.toCharArray();
        char[] d = new char[s1.length()];

        for (int i = 0; i < s1.length(); i++) {
            d[i] = (char) (c[i] + 3);
        }

        String s2 = new String(d);
        System.out.println("
Encrypted: " + s2);

        char[] d1 = new char[s2.length()];
        for (int i = 0; i < s2.length(); i++) {
            d1[i] = (char) (d[i] - 3);
        }

        String s3 = new String(d1);
        System.out.println("Decrypted: " + s3);
    }
}
