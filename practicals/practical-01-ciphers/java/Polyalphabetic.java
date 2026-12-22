import java.io.*;

public class Polyalphabetic {
    public static void main(String[] args) throws IOException {
        int t = 0, u = 0;
        System.out.println("Polyalphabetic (Vigenere) Cipher");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter the text (lowercase): ");
        String s1 = br.readLine();
        char[] m = s1.toCharArray();

        System.out.print("Enter the key (lowercase): ");
        String s2 = br.readLine();
        char[] kk = s2.toCharArray();

        char[] k = new char[m.length];
        char[] ct = new char[m.length];
        char[] pt = new char[m.length];
        char[][] mat = new char[26][26];

        for (int i = 0; i < s1.length(); i++) {
            k[i] = kk[i % s2.length()];
        }

        for (int i = 0; i < 26; i++) {
            int l = 97 + i;
            for (int j = 0; j < 26; j++) {
                int d = l + j;
                mat[i][j] = (char) (d > 122 ? d - 26 : d);
            }
        }

        // Display Vigenere table
        for (int i = 0; i < 26; i++) {
            for (int j = 0; j < 26; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }

        // Encryption
        for (int q = 0; q < m.length; q++) {
            for (int i = 0; i < 26; i++) {
                if (mat[i][0] == k[q]) t = i;
            }
            for (int i = 0; i < 26; i++) {
                if (mat[0][i] == m[q]) u = i;
            }
            ct[q] = (m[q] == ' ') ? '`' : mat[t][u];
        }
        System.out.println(new String(ct) + " -> Cipher text");

        // Decryption
        for (int q = 0; q < m.length; q++) {
            for (int i = 0; i < 26; i++) {
                if (mat[i][0] == k[q]) t = i;
            }
            for (int i = 0; i < 26; i++) {
                if (mat[t][i] == ct[q]) u = i;
            }
            pt[q] = (ct[q] == '`') ? ' ' : mat[0][u];
        }
        System.out.println(new String(pt) + " -> Plain text");
    }
}
