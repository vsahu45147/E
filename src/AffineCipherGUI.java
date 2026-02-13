import javax.swing.*;
import java.awt.*;

public class AffineCipherGUI {
    private static final int MODULUS = 26;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> createAndShowGUI());
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Affine Cipher");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 350);
        frame.setLayout(new BorderLayout());

        // Colors (RGB format)
        Color bgColor = new Color(240, 248, 255);  // AliceBlue
        Color btnColor = new Color(72, 61, 139);   // DarkSlateBlue
        Color textColor = new Color(0, 0, 0);      // Black

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2, 10, 10));
        panel.setBackground(bgColor);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblPlain = new JLabel("Plaintext:");
        JTextField txtPlain = new JTextField();

        JLabel lblK1 = new JLabel("Multiplicative key (k1):");
        JTextField txtK1 = new JTextField();

        JLabel lblK2 = new JLabel("Additive key (k2):");
        JTextField txtK2 = new JTextField();

        JLabel lblCipher = new JLabel("Ciphertext:");
        JTextField txtCipher = new JTextField();
        txtCipher.setEditable(false);

        JLabel lblDecrypted = new JLabel("Decrypted text:");
        JTextField txtDecrypted = new JTextField();
        txtDecrypted.setEditable(false);

        JButton btnEncrypt = new JButton("Encrypt");
        JButton btnDecrypt = new JButton("Decrypt");
        btnEncrypt.setBackground(btnColor);
        btnEncrypt.setForeground(Color.WHITE);
        btnDecrypt.setBackground(btnColor);
        btnDecrypt.setForeground(Color.WHITE);

        btnEncrypt.addActionListener(e -> {
            try {
                String plaintext = txtPlain.getText().toLowerCase().replaceAll("[^a-z]", "");
                int k1 = Integer.parseInt(txtK1.getText());
                int k2 = Integer.parseInt(txtK2.getText());
                String cipher = encrypt(plaintext, k1, k2);
                txtCipher.setText(cipher);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnDecrypt.addActionListener(e -> {
            try {
                String ciphertext = txtCipher.getText();
                int k1 = Integer.parseInt(txtK1.getText());
                int k2 = Integer.parseInt(txtK2.getText());
                String decrypted = decrypt(ciphertext, k1, k2);
                txtDecrypted.setText(decrypted);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        panel.add(lblPlain); panel.add(txtPlain);
        panel.add(lblK1); panel.add(txtK1);
        panel.add(lblK2); panel.add(txtK2);
        panel.add(lblCipher); panel.add(txtCipher);
        panel.add(lblDecrypted); panel.add(txtDecrypted);
        panel.add(btnEncrypt); panel.add(btnDecrypt);

        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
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

    public static String decrypt(String ciphertext, int k1, int k2) {
        int k1Inv = modInverse(k1, MODULUS);
        StringBuilder plaintext = new StringBuilder();
        for (char c : ciphertext.toCharArray()) {
            int cipherValue = c - 'a';
            int plainValue = (cipherValue - k2 + MODULUS) * k1Inv % MODULUS;
            plaintext.append((char) (plainValue + 'a'));
        }
        return plaintext.toString();
    }

    public static int modInverse(int a, int m) {
        a = a % m;
        for (int x = 1; x < m; x++) {
            if ((a * x) % m == 1) {
                return x;
            }
        }
        throw new IllegalArgumentException("Multiplicative key has no inverse modulo " + m);
    }
}
