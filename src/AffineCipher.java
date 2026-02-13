import java.util.Scanner;

public class AffineCipher {
    private static final int MODULUS = 26;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter plaintext: ");
        String plaintext = sc.nextLine();
        System.out.print("Enter multiplicative key: ");
        int k1 = sc.nextInt();
        System.out.print("Enter additive key: ");
        int k2 = sc.nextInt();

        String ciphertext = encrypt(plaintext, k1, k2);
        System.out.println("Ciphertext: " + ciphertext);
        System.out.println("Decrypted message: " + decrypt(ciphertext, k1, k2));
    }

    public static String encrypt(String plaintext, int k1, int k2) {
        StringBuilder ciphertext = new StringBuilder();
        for (char c : plaintext.toCharArray()) {
            int plainValue = c - 'a';
            int cipherValue = (plainValue * k1 + k2) % MODULUS;
            ciphertext.append((char) (cipherValue + 'a'));
        }
        return ciphertext.toString();
    }

    public static StringBuilder decrypt(String ciphertext, int k1, int k2) {
        int k1Inv = modInverse(k1, MODULUS);
        StringBuilder plaintext = new StringBuilder();
        for (char c : ciphertext.toCharArray()) {
            int cipherValue = c - 'a';
            int plainValue = (cipherValue - k2 + MODULUS) * k1Inv % MODULUS;
            plaintext.append((char) (plainValue + 'a'));
        }
        return plaintext;
		

	}

	private static int modInverse(int k1, int modulus2) {
		// TODO Auto-generated method stub
		return 0;
	}

}
