import java.io.*;
import java.math.BigInteger;

public class RSA {
    static boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int p, q;

        while (true) {
            System.out.print("Enter prime value of p: ");
            p = Integer.parseInt(br.readLine());
            if (isPrime(p)) break;
            System.out.println("Number entered is not prime, re-enter it.");
        }

        while (true) {
            System.out.print("Enter prime value of q: ");
            q = Integer.parseInt(br.readLine());
            if (isPrime(q)) break;
            System.out.println("Number entered is not prime, re-enter it.");
        }

        int n = p * q;
        int z = (p - 1) * (q - 1);
        System.out.print("Enter value of e (coprime with " + z + "): ");
        int e = Integer.parseInt(br.readLine());

        int d = 0;
        while (((d * e) % z) != 1) {
            d++;
        }

        System.out.println("Public Key is (" + n + ", " + e + ")");
        System.out.println("Private Key is (" + n + ", " + d + ")");

        System.out.print("Enter numeric data to be encrypted (< " + n + "): ");
        BigInteger data = new BigInteger(br.readLine());
        BigInteger bigN = BigInteger.valueOf(n);

        BigInteger sent = data.modPow(BigInteger.valueOf(e), bigN);
        System.out.println("Encrypted Message is: " + sent);

        BigInteger rec = sent.modPow(BigInteger.valueOf(d), bigN);
        System.out.println("Decrypted Message is: " + rec);
    }
}
