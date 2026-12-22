import java.io.*;

public class PlayFair {
    String key = "";
    String key2 = "";
    String text = "";
    char[][] keyArray = new char[5][5];

    public void keySetter(String k) {
        k = k.toLowerCase().replace('j', 'i').replaceAll("[^a-z]", "");
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < k.length(); i++) {
            char ch = k.charAt(i);
            if (str.indexOf(String.valueOf(ch)) == -1) {
                str.append(ch);
            }
        }
        key = str.toString();
        matrixBuilder();
    }

    public void matrixBuilder() {
        StringBuilder sb = new StringBuilder(key);
        for (int i = 0; i < 26; i++) {
            char current = (char) (i + 97);
            if (current != 'j' && key.indexOf(current) == -1) {
                sb.append(current);
            }
        }
        key2 = sb.toString();
        int a = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                keyArray[i][j] = key2.charAt(a++);
                System.out.print(keyArray[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void stringConversion(String input) {
        String altered = input.toLowerCase().replace('j', 'i').replaceAll("[^a-z]", "");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < altered.length()) {
            char first = altered.charAt(i);
            sb.append(first);
            if (i + 1 < altered.length()) {
                char second = altered.charAt(i + 1);
                if (first == second) {
                    sb.append('x');
                    i += 1;
                } else {
                    sb.append(second);
                    i += 2;
                }
            } else {
                sb.append('x');
                i += 1;
            }
        }
        text = sb.toString();
        System.out.println("Prepared text: " + text);
    }

    public int[] getDimensions(char letter) {
        int[] pos = new int[2];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (keyArray[i][j] == letter) {
                    pos[0] = i;
                    pos[1] = j;
                    return pos;
                }
            }
        }
        return pos;
    }

    public void encrypt() {
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < text.length(); i += 2) {
            int[] c = getDimensions(text.charAt(i));
            int[] d = getDimensions(text.charAt(i + 1));
            if (c[0] == d[0]) {
                c[1] = (c[1] + 1) % 5;
                d[1] = (d[1] + 1) % 5;
            } else if (c[1] == d[1]) {
                c[0] = (c[0] + 1) % 5;
                d[0] = (d[0] + 1) % 5;
            } else {
                int temp = c[1];
                c[1] = d[1];
                d[1] = temp;
            }
            code.append(keyArray[c[0]][c[1]]).append(keyArray[d[0]][d[1]]);
        }
        System.out.println("Encrypted text: " + code);
    }

    public void decrypt() {
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < text.length(); i += 2) {
            int[] c = getDimensions(text.charAt(i));
            int[] d = getDimensions(text.charAt(i + 1));
            if (c[0] == d[0]) {
                c[1] = (c[1] + 4) % 5;
                d[1] = (d[1] + 4) % 5;
            } else if (c[1] == d[1]) {
                c[0] = (c[0] + 4) % 5;
                d[0] = (d[0] + 4) % 5;
            } else {
                int temp = c[1];
                c[1] = d[1];
                d[1] = temp;
            }
            code.append(keyArray[c[0]][c[1]]).append(keyArray[d[0]][d[1]]);
        }
        System.out.println("Decrypted text: " + code);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PlayFair p = new PlayFair();
        System.out.print("Enter the key: ");
        p.keySetter(br.readLine());
        int ch;
        do {
            System.out.print("
1. Encrypt
2. Decrypt
3. Exit
Choice: ");
            ch = Integer.parseInt(br.readLine());
            switch (ch) {
                case 1:
                    System.out.print("Enter Text to be Encrypted: ");
                    p.stringConversion(br.readLine());
                    p.encrypt();
                    break;
                case 2:
                    System.out.print("Enter Text to be Decrypted: ");
                    p.stringConversion(br.readLine());
                    p.decrypt();
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (ch != 3);
    }
}
