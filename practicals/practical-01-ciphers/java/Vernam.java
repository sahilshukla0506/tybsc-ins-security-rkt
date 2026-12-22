import java.io.*;

public class Vernam {
    public static void main(String[] args) throws IOException {
        String text = "HELLO";
        String key = "XYZHG";
        char[] arText = text.toCharArray();
        char[] arKey = key.toCharArray();
        char[] encoded = new char[arText.length];

        System.out.println("Plaintext: " + text);
        System.out.println("Key:       " + key);

        System.out.println("
Encrypted (XOR char codes):");
        for (int i = 0; i < arText.length; i++) {
            encoded[i] = (char) (arText[i] ^ arKey[i]);
            System.out.printf("%c ^ %c = %d (0x%02X)%n", arText[i], arKey[i], (int) encoded[i], (int) encoded[i]);
        }

        System.out.println("
Decrypted text:");
        StringBuilder decoded = new StringBuilder();
        for (int i = 0; i < encoded.length; i++) {
            char temp = (char) (encoded[i] ^ arKey[i]);
            decoded.append(temp);
        }
        System.out.println(decoded);
    }
}
