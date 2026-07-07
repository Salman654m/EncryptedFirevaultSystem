package app;

import java.io.File;
import util.AESUtil;

public class AESTest {

    public static void main(String[] args) {

        try {

            File input = new File("C:\\Users\\Salman\\sample.txt");

            File encrypted = new File("uploads/test.enc");

            AESUtil.encryptFile(input, encrypted);

            System.out.println("Encryption Successful");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}