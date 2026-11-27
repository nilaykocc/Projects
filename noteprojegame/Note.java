
package noteprojegame;

import java.awt.*;

public class Note {

    String text;
    int noteX;
    int noteY;
    int rightBoxNumber;
    int size = 60;

    public Note(String text, int noteX, int noteY, int rightBoxNumber) {
        this.text = text;
        this.noteX = noteX;
        this.noteY = noteY;
        this.rightBoxNumber = rightBoxNumber;
    }

    public boolean isInside(int mouseX, int mouseY) {
        return mouseX >= noteX && mouseX <= noteX + size
                && mouseY >= noteY && mouseY <= noteY + size;
    }

    public void draw(Graphics g) {
        g.setColor(Color.ORANGE);
        g.fillOval(noteX, noteY, size, size);
        g.setColor(Color.BLACK);
        g.drawOval(noteX, noteY, size, size);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString(text, noteX + 14, noteY + 38);
    }
}
