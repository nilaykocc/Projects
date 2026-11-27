
package gamee;
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class Gamee {
static int y=0,score=0,missed=0;
static boolean leftKey=false,rightKey=false;
   
    public static void main(String[] args) {
        
       Random rnd=new Random();
       JFrame frame=new JFrame();
       JPanel panel=new JPanel(null);
       panel.setFocusable(true);
       
       JLabel shape=new JLabel("❤️",SwingConstants.CENTER);
       shape.setOpaque(true);
       shape.setFont(new Font("sansSerif",Font.BOLD,20));
       shape.setForeground(Color.blue);
       shape.setBounds(100, 0, 30, 40);
       panel.add(shape);
       
       JLabel box=new JLabel();
       box.setOpaque(true);
       box.setBackground(Color.black);
       box.setBounds(130, 310, 80, 20);
       panel.add(box);
       
       JLabel ms=new JLabel("Score: 0 | Missed: 0",SwingConstants.CENTER);
       JSlider speed=new JSlider(5,100,40);
       speed.setFocusable(false);
       
       panel.addKeyListener(new KeyAdapter(){
           
           
           @Override
           public void keyPressed(KeyEvent e) {
              if(e.getKeyCode()==KeyEvent.VK_LEFT)leftKey=true;
              if(e.getKeyCode()==KeyEvent.VK_RIGHT)rightKey=true;
           }
           
           @Override
           public void keyReleased(KeyEvent e) {
                 if(e.getKeyCode()==KeyEvent.VK_LEFT)leftKey=false;
              if(e.getKeyCode()==KeyEvent.VK_RIGHT)rightKey=false;
           }

       });
       
       Timer timer=new Timer(16,e->{
           y+=4;
           int boxX=box.getX();
           if(leftKey)boxX-=5;
           if(rightKey)boxX+=5;
           
           box.setBounds(boxX, box.getY(), box.getWidth(), box.getHeight());
           
           if(y>=300){
               int shapeX=shape.getX();
               
               if(shapeX>=box.getX() && shapeX<=box.getX()+box.getWidth()){
                   score++;
               }else{
                   missed++;
               }
               ms.setText("Score: "+score+"  Missed: "+missed);
               y=0;
             shape.setLocation(rnd.nextInt(panel.getWidth()-40), 0);
           }
           
           shape.setBounds(shape.getX(), y, 40, 50);
           
           
       });
       
        
        speed.addChangeListener(e-> timer.setDelay(speed.getValue()));
        timer.start();
        
        
           frame.add(ms,BorderLayout.NORTH);
           frame.add(panel,BorderLayout.CENTER);
           frame.add(speed,BorderLayout.SOUTH);
        
           frame.setSize(420, 350);
           frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
           frame.setVisible(true);
           panel.requestFocusInWindow();
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
