import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.regex.Pattern;

public class SecurePasswordChecker {

  private static final String[] RULES = {
     "At least 8 characters",
     "Contains uppercase letters",
     "Contains lowercase letters",
     "Contains digits",
     "Contains special characters"
  };

  private static final Pattern[] PATTERNS = {
     Pattern.compile(".{8,}"),
     Pattern.compile(".*[A-Z].*"),
     Pattern.compile(".*[a-z].*"),
     Pattern.compile(".*\\d.*"),
     Pattern.compile(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*")
};

public static void main(String[] args) {
  JFrame frame = new JFrame("Secure Password Strength Checker");
  frame.setSize(640, 500);
  frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  frame.getContentPane().setBackground(new Color(30, 30, 30));
  frame.setLayout(new BorderLayout());

     JPanel panel = new JPanel();
     panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
     panel.setBorder(new EmptyBorder(20, 20, 20, 20));
     panel.setBackground(new Color(30, 30, 30));

     JLabel title = new JLabel("\uD83D\uDD10 Secure Password Checker");
     title.setFont(new Font("Arial", Font.BOLD, 18));
     title.setForeground(Color.WHITE);
     title.setAlignmentX(Component.CENTER_ALIGNMENT);

     JPanel inputPanel1 = new JPanel(new FlowLayout());
     inputPanel1.setBackground(new Color(30, 30, 30));
     JPasswordField passwordField = new JPasswordField(20);
     JPasswordField confirmField = new JPasswordField(20);
     JButton toggleButton = new JButton("Show");

     JPanel inputPanel2 = new JPanel(new FlowLayout());
     inputPanel2.setBackground(new Color(30, 30, 30));

     inputPanel1.add(new JLabel("Password: "));
     inputPanel1.add(passwordField);
     inputPanel1.add(toggleButton);

     inputPanel2.add(new JLabel("Confirm: "));
inputPanel2.add(confirmField);

JProgressBar progressBar = new JProgressBar(0, 100);
progressBar.setStringPainted(true);
progressBar.setPreferredSize(new Dimension(500, 20));

JLabel resultLabel = new JLabel(" ");
resultLabel.setFont(new Font("Arial", Font.BOLD, 14));
resultLabel.setForeground(Color.WHITE);
resultLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

JTextArea suggestionBox = new JTextArea(4, 50);
suggestionBox.setEditable(false);
suggestionBox.setWrapStyleWord(true);
suggestionBox.setLineWrap(true);
suggestionBox.setBackground(new Color(45, 45, 45));
suggestionBox.setForeground(Color.LIGHT_GRAY);
suggestionBox.setFont(new Font("Arial", Font.PLAIN, 12));
suggestionBox.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

JTextArea hashBox = new JTextArea(2, 50);
hashBox.setEditable(false);
hashBox.setWrapStyleWord(true);
hashBox.setLineWrap(true);
hashBox.setBackground(new Color(45, 45, 45));
hashBox.setForeground(Color.CYAN);
hashBox.setFont(new Font("Monospaced", Font.PLAIN, 11));
hashBox.setBorder(BorderFactory.createTitledBorder("SHA-256 Hash"));

panel.add(title);
panel.add(Box.createVerticalStrut(10));
panel.add(inputPanel1);
panel.add(inputPanel2);
panel.add(Box.createVerticalStrut(10));
panel.add(progressBar);
panel.add(Box.createVerticalStrut(10));
panel.add(resultLabel);
panel.add(Box.createVerticalStrut(10));
panel.add(suggestionBox);
panel.add(Box.createVerticalStrut(10));
panel.add(hashBox);

frame.add(panel);
frame.setVisible(true);

passwordField.setEchoChar('\u2022');
confirmField.setEchoChar('\u2022');

toggleButton.addActionListener(e -> {
   char echo = passwordField.getEchoChar() == '\u2022' ? (char) 0 : '\u2022';
   passwordField.setEchoChar(echo);
   confirmField.setEchoChar(echo);
   toggleButton.setText(echo == '\u2022' ? "Show" : "Hide");
});

KeyAdapter update = new KeyAdapter() {
  public void keyReleased(KeyEvent e) {
    String password = new String(passwordField.getPassword());
    String confirm = new String(confirmField.getPassword());
    int score = 0;
    ArrayList<String> suggestions = new ArrayList<>();

     for (int i = 0; i < PATTERNS.length; i++) {
        if (PATTERNS[i].matcher(password).find()) {
           score++;
        } else {
           suggestions.add(RULES[i]);
        }
     }
         int percent = (score * 100) / PATTERNS.length;
         progressBar.setValue(percent);

         if (percent <= 40) {
            resultLabel.setText("Weak");
            resultLabel.setForeground(Color.RED);
            progressBar.setForeground(Color.RED);
         } else if (percent <= 80) {
            resultLabel.setText("Moderate");
            resultLabel.setForeground(Color.ORANGE);
            progressBar.setForeground(Color.ORANGE);
         } else {
            resultLabel.setText("Strong");
            resultLabel.setForeground(Color.GREEN);
            progressBar.setForeground(Color.GREEN);
         }

         if (suggestions.isEmpty()) {
            suggestionBox.setText("Great job! Your password is strong.");
         } else {
            suggestionBox.setText("Suggestions:\n- " + String.join("\n- ", suggestions));
         }

         if (password.equals(confirm) && !password.isEmpty()) {
            try {
               MessageDigest md = MessageDigest.getInstance("SHA-256");
               byte[] hash = md.digest(password.getBytes());
               StringBuilder hex = new StringBuilder();
               for (byte b : hash) {
                  hex.append(String.format("%02x", b));
               }
               hashBox.setText(hex.toString());
            } catch (Exception ex) {
               hashBox.setText("Hashing Error.");
                    }
                 } else {
                    hashBox.setText("Passwords do not match.");
                 }
             }
        };

        passwordField.addKeyListener(update);
        confirmField.addKeyListener(update);
    }
}
