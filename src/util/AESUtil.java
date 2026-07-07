package util;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.io.*;

public class AESUtil {

    private static final String KEY_FILE = "secret.key";

    private static SecretKey getSecretKey() throws Exception {

        File keyFile = new File(KEY_FILE);

        if (keyFile.exists()) {

            FileInputStream fis = new FileInputStream(keyFile);

            byte[] keyBytes = fis.readAllBytes();

            fis.close();

            return new SecretKeySpec(keyBytes, "AES");

        } else {

            KeyGenerator keyGen = KeyGenerator.getInstance("AES");
            keyGen.init(128);

            SecretKey key = keyGen.generateKey();

            FileOutputStream fos = new FileOutputStream(keyFile);

            fos.write(key.getEncoded());

            fos.close();

            return key;
        }
    }

    public static void encryptFile(File inputFile, File outputFile) throws Exception {

        SecretKey key = getSecretKey();

        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");

        cipher.init(Cipher.ENCRYPT_MODE, key);

        FileInputStream fis = new FileInputStream(inputFile);

        FileOutputStream fos = new FileOutputStream(outputFile);

        byte[] inputBytes = fis.readAllBytes();

        byte[] outputBytes = cipher.doFinal(inputBytes);

        fos.write(outputBytes);

        fis.close();

        fos.close();
    }

    public static void decryptFile(File inputFile, File outputFile) throws Exception {

        SecretKey key = getSecretKey();

        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");

        cipher.init(Cipher.DECRYPT_MODE, key);

        FileInputStream fis = new FileInputStream(inputFile);

        FileOutputStream fos = new FileOutputStream(outputFile);

        byte[] inputBytes = fis.readAllBytes();

        byte[] outputBytes = cipher.doFinal(inputBytes);

        fos.write(outputBytes);

        fis.close();

        fos.close();
    }

}