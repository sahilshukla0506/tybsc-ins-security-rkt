import java.io.*;
import java.math.BigInteger;
import java.security.MessageDigest;

public class MD5 {
    public static String getMD5(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(input.getBytes("UTF-8"));
            BigInteger num = new BigInteger(1, digest);
            StringBuilder hashtext = new StringBuilder(num.toString(16));
            while (hashtext.length() < 32) {
                hashtext.insert(0, '0');
            }
            return hashtext.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws IOException {
        System.out.println(getMD5("HelloWorld"));
    }
}
