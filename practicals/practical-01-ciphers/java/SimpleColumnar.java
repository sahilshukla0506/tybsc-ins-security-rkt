import java.util.*;

public class SimpleColumnar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter plaintext (lowercase, no spaces): ");
        String message = sc.next();
        System.out.print("Enter numeric column key (e.g. 3142): ");
        String key = sc.next();

        int columnCount = key.length();
        int rowCount = (int) Math.ceil((double) message.length() / columnCount);
        int[][] plainText = new int[rowCount][columnCount];
        int[][] cipherText = new int[rowCount][columnCount];

        System.out.println("
----- Encryption -----");
        cipherText = encrypt(plainText, cipherText, message, rowCount, columnCount, key);

        StringBuilder ct = new StringBuilder();
        for (int i = 0; i < columnCount; i++) {
            for (int j = 0; j < rowCount; j++) {
                ct.append(cipherText[j][i] == 0 ? 'x' : (char) cipherText[j][i]);
            }
        }
        System.out.println("Cipher Text: " + ct);

        System.out.println("
----- Decryption -----");
        plainText = decrypt(new int[rowCount][columnCount], cipherText, rowCount, columnCount, key);

        StringBuilder pt = new StringBuilder();
        for (int i = 0; i < rowCount; i++) {
            for (int j = 0; j < columnCount; j++) {
                if (plainText[i][j] != 0) {
                    pt.append((char) plainText[i][j]);
                }
            }
        }
        System.out.println("Plain Text: " + pt);
        sc.close();
    }

    static int[][] encrypt(int[][] plainText, int[][] cipherText, String message,
                           int rowCount, int columnCount, String key) {
        int k = 0;
        for (int i = 0; i < rowCount; i++) {
            for (int j = 0; j < columnCount; j++) {
                if (k < message.length()) {
                    plainText[i][j] = message.charAt(k++);
                }
            }
        }
        for (int i = 0; i < columnCount; i++) {
            int currentCol = (key.charAt(i) - '0') - 1;
            for (int j = 0; j < rowCount; j++) {
                cipherText[j][i] = plainText[j][currentCol];
            }
        }
        System.out.println("Cipher Array (read column by column):");
        for (int i = 0; i < rowCount; i++) {
            for (int j = 0; j < columnCount; j++) {
                System.out.print((cipherText[i][j] == 0 ? 'x' : (char) cipherText[i][j]) + "	");
            }
            System.out.println();
        }
        return cipherText;
    }

    static int[][] decrypt(int[][] plainText, int[][] cipherText,
                           int rowCount, int columnCount, String key) {
        for (int i = 0; i < columnCount; i++) {
            int currentCol = (key.charAt(i) - '0') - 1;
            for (int j = 0; j < rowCount; j++) {
                plainText[j][currentCol] = cipherText[j][i];
            }
        }
        System.out.println("Plain Array (read row by row):");
        for (int i = 0; i < rowCount; i++) {
            for (int j = 0; j < columnCount; j++) {
                System.out.print((plainText[i][j] == 0 ? ' ' : (char) plainText[i][j]) + "	");
            }
            System.out.println();
        }
        return plainText;
    }
}
