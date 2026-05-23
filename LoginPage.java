import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginPage extends JFrame implements ActionListener {

    JLabel title, userLabel, passLabel;
    JTextField userField;
    JPasswordField passField;

    JButton loginButton, resetButton;

    LoginPage() {

        // TITLE

        title = new JLabel("LOGIN PAGE");
        title.setBounds(140, 30, 300, 40);

        title.setFont(new Font("Arial", Font.BOLD, 24));

        title.setForeground(Color.CYAN);

        // USERNAME

        userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 120, 100, 30);

        userLabel.setForeground(Color.WHITE);

        userField = new JTextField();
        userField.setBounds(170, 120, 180, 30);

        // PASSWORD

        passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 190, 100, 30);

        passLabel.setForeground(Color.WHITE);

        passField = new JPasswordField();
        passField.setBounds(170, 190, 180, 30);

        // BUTTONS

        loginButton = new JButton("Login");
        loginButton.setBounds(70, 280, 120, 40);

        loginButton.setBackground(Color.GREEN);

        resetButton = new JButton("Reset");
        resetButton.setBounds(220, 280, 120, 40);

        resetButton.setBackground(Color.ORANGE);

        // EVENTS

        loginButton.addActionListener(this);
        resetButton.addActionListener(this);

        // ADD COMPONENTS

        add(title);

        add(userLabel);
        add(userField);

        add(passLabel);
        add(passField);

        add(loginButton);
        add(resetButton);

        // FRAME SETTINGS

        setTitle("Login Page");

        setSize(450, 450);

        setLayout(null);

        getContentPane().setBackground(Color.DARK_GRAY);

        setVisible(true);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {

        // LOGIN BUTTON

        if (e.getSource() == loginButton) {

            String username = userField.getText();

            String password = String.valueOf(passField.getPassword());

            if (username.equals("admin") &&
                password.equals("1234")) {

                JOptionPane.showMessageDialog(this,
                        "Login Successful");

                new StudentResultAnalyzer();

                dispose();
            }

            else {

                JOptionPane.showMessageDialog(this,
                        "Invalid Username or Password");
            }
        }

        // RESET BUTTON

        if (e.getSource() == resetButton) {

            userField.setText("");

            passField.setText("");
        }
    }

    public static void main(String[] args) {

        new LoginPage();
    }
}