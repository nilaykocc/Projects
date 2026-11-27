
package noteprojegame;

import javax.swing.*;

public class GameFrame extends JFrame {

    public GameFrame() {
        setTitle("Note Game");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        add(new GamePanel());
        pack();
        setLocationRelativeTo(null);
    }
}