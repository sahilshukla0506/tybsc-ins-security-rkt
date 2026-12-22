import java.io.*;

public class MonoAlphabetic {
    public static void main(String[] args) throws IOException {
        System.out.println("Monoalphabetic Cipher");
        System.out.print("Enter the text (lowercase): ");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s1 = br.readLine();
        char[] userText = s1.toCharArray();

        char[] normal = {
            'a','b','c','d','e','f','g','h','i','j','k','l','m',
            'n','o','p','q','r','s','t','u','v','w','x','y','z'
        };
        // Fixed duplicate 'x' in the original handout (mapped 's' -> 'u' instead)
        char[] cipher = {
            'r','i','t','e','s','h','v','w','a','k','m','y','p',
            'o','j','f','x','q','u','d','g','z','c','n','l','b'
        };

        char[] encry = new char[userText.length];
        char[] decry = new char[userText.length];

        // Encryption
        for (int i = 0; i < userText.length; i++) {
            encry[i] = userText[i];
            for (int j = 0; j < 26; j++) {
                if (normal[j] == userText[i]) {
                    encry[i] = cipher[j];
                    break;
                }
            }
        }

        // Decryption
        for (int i = 0; i < userText.length; i++) {
            decry[i] = encry[i];
            for (int j = 0; j < 26; j++) {
                if (cipher[j] == encry[i]) {
                    decry[i] = normal[j];
                    break;
                }
            }
        }

        System.out.println("
" + new String(userText) + " -> Your Input Plain Text");
        System.out.println(new String(encry) + " -> After Encryption");
        System.out.println(new String(decry) + " -> After Decryption");
    }
}
