package noteprojegame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CreateAccountFrame extends JFrame implements ActionListener {

    JLabel usernameLabel = new JLabel("Username:");
    JLabel passwordLabel = new JLabel("Password (at least 8 characters):");
    JLabel messageLabel = new JLabel("");
    JTextField usernameField = new JTextField();
    JPasswordField passwordField = new JPasswordField();
    JButton createButton = new JButton("Create");

    public CreateAccountFrame() {
        setTitle("Create Account");
        setSize(400, 330);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        usernameLabel.setBounds(50, 30, 300, 25);
        usernameField.setBounds(50, 55, 280, 30);
        passwordLabel.setBounds(50, 100, 300, 25);
        passwordField.setBounds(50, 125, 280, 30);
        createButton.setBounds(130, 180, 120, 35);
        messageLabel.setBounds(50, 230, 300, 25);
        messageLabel.setForeground(Color.RED);

        add(usernameLabel);
        add(usernameField);
        add(passwordLabel);
        add(passwordField);
        add(createButton);
        add(messageLabel);

        createButton.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (username.equals("")) {
            messageLabel.setText("Username cannot be empty!");
        } else if (password.length() < 8) {
            messageLabel.setText("Password must have at least 8 characters!");
        } else {
            dispose();
            LevelsFrame levelsFrame = new LevelsFrame(username);
            levelsFrame.setVisible(true);
        }
    }
}
