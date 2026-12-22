import java.io.*;
import javax.crypto.*;
import javax.crypto.spec.SecretKeySpec;

public class HMAC {
    public static void main(String[] args) throws IOException {
        System.out.println(hmacDigest("the quick brown fox jumps over the lazy dog", "key", "HmacSHA1"));
    }

    public static String hmacDigest(String msg, String keystr, String algo) {
        try {
            SecretKeySpec key = new SecretKeySpec(keystr.getBytes("UTF-8"), algo);
            Mac m = Mac.getInstance(algo);
            m.init(key);
            byte[] b = m.doFinal(msg.getBytes("ASCII"));
            StringBuilder hash = new StringBuilder();
            for (byte value : b) {
                String hex = Integer.toHexString(0xFF & value);
                if (hex.length() == 1) {
                    hash.append('0');
                }
                hash.append(hex);
            }
            return hash.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
