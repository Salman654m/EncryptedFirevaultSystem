package app;

	import java.io.File;

	import util.AESUtil;

	public class DecryptTest {

	    public static void main(String[] args) {

	        try {

	            File original = new File("C:\\Users\\Salman\\Downloads\\myresumeNT.pdf");

	            File encrypted = new File("uploads\\sample.enc");

	            File decrypted = new File("C:\\Users\\Salman\\Desktop\\sample_decrypted.txt");

	            AESUtil.encryptFile(original, encrypted);

	            AESUtil.decryptFile(encrypted, decrypted);

	            System.out.println("Encryption and Decryption Successful");

	        } catch (Exception e) {

	            e.printStackTrace();

	        }

	    }

	}
