
package noteprojegame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LevelsFrame extends JFrame implements ActionListener {

    JLabel welcomeLabel = new JLabel();
    JLabel level1Label = new JLabel("Level 1", SwingConstants.CENTER);
    JLabel level2Label = new JLabel("Level 2 - Locked", SwingConstants.CENTER);
    JLabel level3Label = new JLabel("Level 3 - Locked", SwingConstants.CENTER);
    JButton startButton = new JButton("Start");

    public LevelsFrame(String username) {
        setTitle("Levels");
        setSize(800, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        welcomeLabel.setText("Welcome, " + username + "!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 22));
        welcomeLabel.setBounds(30, 20, 500, 30);

        level1Label.setBounds(50, 80, 200, 180);
        level2Label.setBounds(290, 80, 200, 180);
        level3Label.setBounds(530, 80, 200, 180);

        level1Label.setOpaque(true);
        level2Label.setOpaque(true);
        level3Label.setOpaque(true);

        level1Label.setBackground(new Color(120, 190, 255));
        level2Label.setBackground(Color.LIGHT_GRAY);
        level3Label.setBackground(Color.LIGHT_GRAY);

        level1Label.setFont(new Font("Arial", Font.BOLD, 24));
        level2Label.setFont(new Font("Arial", Font.BOLD, 24));
        level3Label.setFont(new Font("Arial", Font.BOLD, 24));

        startButton.setBounds(330, 300, 140, 40);

        add(welcomeLabel);
        add(level1Label);
        add(level2Label);
        add(level3Label);
        add(startButton);

        startButton.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        dispose();
        GameFrame gameFrame = new GameFrame();
        gameFrame.setVisible(true);
    }
}
