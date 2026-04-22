import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CaesarCipherGUI extends JFrame {

    private JTextArea inputText;
    private JTextArea outputText;
    private JTextField keyField;
    private JButton encryptButton;
    private JButton decryptButton;

    public CaesarCipherGUI() {
        setTitle("Caesar Cipher");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Key input
        JPanel keyPanel = new JPanel(new FlowLayout());
        keyPanel.add(new JLabel("Key (1–25): "));
        keyField = new JTextField(5);
        keyPanel.add(keyField);

        // Text areas
        inputText = new JTextArea(5, 40);
        outputText = new JTextArea(5, 40);
        outputText.setEditable(false);

        // Label + input box (English text)
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.add(new JLabel("Enter the text to encrypt or decrypt:"), BorderLayout.NORTH);
        inputPanel.add(new JScrollPane(inputText), BorderLayout.CENTER);

        // Buttons
        encryptButton = new JButton("Encrypt");
        decryptButton = new JButton("Decrypt");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(encryptButton);
        buttonPanel.add(decryptButton);

        panel.add(keyPanel, BorderLayout.NORTH);
        panel.add(inputPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(new JLabel("Output:"), BorderLayout.NORTH);
        bottom.add(new JScrollPane(outputText), BorderLayout.CENTER);

        getContentPane().add(panel, BorderLayout.NORTH);
        getContentPane().add(bottom, BorderLayout.CENTER);

        // Button actions
        encryptButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                encryptText();
            }
        });

        decryptButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                decryptText();
            }
        });
    }

    private void encryptText() {
        String text = inputText.getText();
        int key = getKey();
        if (key == -1) return;

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (c >= 'a' && c <= 'z') {
                c = (char) ((c - 'a' + key) % 26 + 'a');
            } else if (c >= 'A' && c <= 'Z') {
                c = (char) ((c - 'A' + key) % 26 + 'A');
            }

            result.append(c);
        }

        outputText.setText(result.toString());
    }

    private void decryptText() {
        String text = inputText.getText();
        int key = getKey();
        if (key == -1) return;

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (c >= 'a' && c <= 'z') {
                c = (char) ((c - 'a' - key + 26) % 26 + 'a');
            } else if (c >= 'A' && c <= 'Z') {
                c = (char) ((c - 'A' - key + 26) % 26 + 'A');
            }

            result.append(c);
        }

        outputText.setText(result.toString());
    }

    private int getKey() {
        try {
            int k = Integer.parseInt(keyField.getText());
            if (k < 1 || k > 25) {
                JOptionPane.showMessageDialog(this, "Key must be between 1 and 25.");
                return -1;
            }
            return k;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid key!");
            return -1;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new CaesarCipherGUI().setVisible(true);
            }
        });
      
    }
}