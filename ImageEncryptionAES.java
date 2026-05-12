// Experiment 6: AES Image Encryption & Decryption
// NOTE: Place an image file named input.jfif in the same directory as this source.
// Output files: encrypted.img and decrypted.jpg
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.io.*;
import java.util.Arrays;

public class ImageEncryptionAES {
    private static final String ALGORITHM = "AES";
    private static final byte[] keyValue = "1234567890123456".getBytes(); // 16-byte key
    public static void main(String[] args) throws Exception {
        File inputFile = new File("input.jfif");
        File encryptedFile = new File("encrypted.img");
        File decryptedFile = new File("decrypted.jpg");

        encryptImage(inputFile, encryptedFile);
        decryptImage(encryptedFile, decryptedFile);
        System.out.println("Image encryption and decryption completed.");
    }

    private static void encryptImage(File input, File output) throws Exception {
        byte[] imageBytes = readFile(input);
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, generateKey());
        byte[] encrypted = cipher.doFinal(imageBytes);
        writeFile(output, encrypted);
    }
    private static void decryptImage(File input, File output) throws Exception {
        byte[] encryptedBytes = readFile(input);
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, generateKey());
        byte[] decrypted = cipher.doFinal(encryptedBytes);
        writeFile(output, decrypted);
    }
    private static SecretKeySpec generateKey() {
        return new SecretKeySpec(Arrays.copyOf(keyValue, 16), ALGORITHM);
    }
    private static byte[] readFile(File file) throws IOException {
        FileInputStream fis = new FileInputStream(file);
        byte[] data = new byte[(int) file.length()];
        fis.read(data);
        fis.close();
        return data;
    }
    private static void writeFile(File file, byte[] data) throws IOException {
        FileOutputStream fos = new FileOutputStream(file);
        fos.write(data);
        fos.close();
    }
}
