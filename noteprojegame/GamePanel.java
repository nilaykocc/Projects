
package noteprojegame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener, MouseListener, MouseMotionListener {

    String[] noteNames = {"Do", "Re", "Mi", "Fa", "Sol", "La", "Si"};
    String[] letterNames = {"C", "D", "E", "F", "G", "A", "B"};

    int playing = 0;
    int levelDone = 1;
    int gameOver = 2;
    int allDone = 3;
    int gameState = 0;

    int level = 1;
    int lives = 4;
    int correctCount = 0;
    int goal = 15;
    int speed = 2;
    int missLine = 460;

    int boxTop = 520;
    int boxWidth = 114;

    Note note;
    boolean holdingNote = false;
    int gapX;
    int gapY;

    Timer timer = new Timer(20, this);
    Random random = new Random();
    JButton button = new JButton();

    public GamePanel() {
        setPreferredSize(new Dimension(800, 600));
        setLayout(null);

        button.setBounds(300, 420, 200, 50);
        button.setVisible(false);
        button.addActionListener(this);
        add(button);

        addMouseListener(this);
        addMouseMotionListener(this);

        startLevel(1);
    }

    public void startLevel(int newLevel) {
        level = newLevel;

        if (level == 1) {
            lives = 4;
            goal = 10;
            speed = 2;
            missLine = 460;
        }
        if (level == 2) {
            lives = 3;
            goal = 10;
            speed = 2;
            missLine = 460;
        }
        if (level == 3) {
            lives = 3;
            goal = 10;
            speed = 3;
            missLine = 540;
        }

        correctCount = 0;
        gameState = playing;
        button.setVisible(false);
        newNote();
        timer.start();
        repaint();
    }

    public void newNote() {
        int randomNumber = random.nextInt(7);
        String text = noteNames[randomNumber];
        if (level > 1) {
            text = letterNames[randomNumber];
        }
        int startX = 50 + random.nextInt(650);
        note = new Note(text, startX, -60, randomNumber);
        holdingNote = false;
    }

    public int getHeadX(int number) {
        return 120 + number * 90;
    }

    public int getHeadY(int number) {
        return 480 - number * 10;
    }

    public int getBoxNumber() {
        int centerX = note.noteX + note.size / 2;
        int centerY = note.noteY + note.size / 2;

        if (level < 3) {
            if (centerY >= boxTop) {
                int number = centerX / boxWidth;
                if (number > 6) {
                    number = 6;
                }
                return number;
            }
            return -1;
        }

        for (int i = 0; i < 7; i++) {
            int distanceX = centerX - getHeadX(i);
            int distanceY = centerY - getHeadY(i);
            if (distanceX * distanceX + distanceY * distanceY <= 900) {
                return i;
            }
        }
        return -1;
    }

    public void checkEnd() {
        if (gameState != playing) {
            return;
        }
        if (lives <= 0) {
            gameState = gameOver;
            timer.stop();
            button.setText("Try Again");
            button.setVisible(true);
        } else if (correctCount >= goal) {
            timer.stop();
            if (level < 3) {
                gameState = levelDone;
                button.setText("Next");
            } else {
                gameState = allDone;
                button.setText("Finish");
            }
            button.setVisible(true);
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == button) {
            if (gameState == levelDone) {
                startLevel(level + 1);
            } else if (gameState == gameOver) {
                startLevel(level);
            } else if (gameState == allDone) {
                System.exit(0);
            }
            return;
        }

        if (gameState != playing) {
            return;
        }

        if (!holdingNote) {
            note.noteY = note.noteY + speed;
            if (note.noteY > missLine) {
                lives--;
                newNote();
            }
        }

        checkEnd();
        repaint();
    }

    public void mousePressed(MouseEvent e) {
        if (gameState == playing && note.isInside(e.getX(), e.getY())) {
            holdingNote = true;
            gapX = e.getX() - note.noteX;
            gapY = e.getY() - note.noteY;
        }
    }

    public void mouseDragged(MouseEvent e) {
        if (holdingNote) {
            note.noteX = e.getX() - gapX;
            note.noteY = e.getY() - gapY;
            repaint();
        }
    }

    public void mouseReleased(MouseEvent e) {
        if (!holdingNote) {
            return;
        }
        holdingNote = false;

        int boxNumber = getBoxNumber();
        if (boxNumber != -1) {
            if (boxNumber == note.rightBoxNumber) {
                correctCount++;
            } else {
                lives--;
            }
            newNote();
        }

        checkEnd();
        repaint();
    }

    public void mouseClicked(MouseEvent e) {
    }

    public void mouseEntered(MouseEvent e) {
    }

    public void mouseExited(MouseEvent e) {
    }

    public void mouseMoved(MouseEvent e) {
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(new Color(240, 248, 255));
        g.fillRect(0, 0, 800, 600);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Level " + level, 20, 35);
        g.drawString("Correct: " + correctCount + " / " + goal, 600, 35);

        g.setColor(Color.RED);
        for (int i = 0; i < lives; i++) {
            g.fillOval(20 + i * 35, 50, 25, 25);
        }

        if (level < 3) {
            drawBoxes(g);
        } else {
            drawStaff(g);
        }

        note.draw(g);

        if (gameState != playing) {
            drawMessage(g);
        }
    }

    public void drawBoxes(Graphics g) {
        g.setFont(new Font("Arial", Font.BOLD, 22));
        for (int i = 0; i < 7; i++) {
            g.setColor(new Color(200, 230, 200));
            g.fillRect(i * boxWidth, boxTop, boxWidth, 80);
            g.setColor(Color.BLACK);
            g.drawRect(i * boxWidth, boxTop, boxWidth, 80);
            g.drawString(noteNames[i], i * boxWidth + 35, boxTop + 45);
        }
    }

    public void drawStaff(Graphics g) {
        g.setColor(Color.BLACK);
        for (int i = 0; i < 5; i++) {
            g.drawLine(60, 380 + i * 20, 740, 380 + i * 20);
        }
        g.drawLine(getHeadX(0) - 20, 480, getHeadX(0) + 20, 480);

        for (int i = 0; i < 7; i++) {
            g.fillOval(getHeadX(i) - 12, getHeadY(i) - 9, 24, 18);
            g.drawLine(getHeadX(i) + 12, getHeadY(i), getHeadX(i) + 12, getHeadY(i) - 45);
        }
    }

    public void drawMessage(Graphics g) {
        g.setColor(new Color(255, 255, 255, 220));
        g.fillRect(0, 0, 800, 600);

        if (gameState == gameOver) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 54));
            g.drawString("Game Over", 270, 250);
        } else {
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 54));
            g.drawString("Congratulations", 190, 200);
            g.setColor(Color.ORANGE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("WOW!", 340, 270);
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.ITALIC, 26));
            g.drawString("\"The best pianist that we never see before\"", 130, 340);
        }
    }
}
