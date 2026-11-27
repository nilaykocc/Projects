
package javaapplication100;
import java.awt.FlowLayout;
import javax.swing.*;

public class JavaApplication100 {

    
    public static void main(String[] args) {
        
        JFrame frame=new JFrame();
        JPanel panel=new JPanel(new FlowLayout());
        
        JLabel pizzaSize=new JLabel("Pizza Size : ");
        JRadioButton small=new JRadioButton("Small  100 TL");
        JRadioButton medium=new JRadioButton("Medium  130 TL");
        JRadioButton large=new JRadioButton("Large 160 TL");
        
        
        ButtonGroup group=new ButtonGroup();
        group.add(small);
        group.add(medium);
        group.add(large);
        medium.setSelected(true);
        
        JLabel c=new JLabel("Curst");
        String[]curst={"Thin","Normal","Chees-filled +20TL"};
        JComboBox<String>cBox=new JComboBox<>(curst);
        
        JCheckBox extra=new JCheckBox("Mushroom(+10)");
        JCheckBox extraa=new JCheckBox("Olives(+10)");
        JCheckBox extraaa=new JCheckBox("Sausage(+20)");
        
        JLabel quantity=new JLabel("Quantity");
        JTextField a=new JTextField(1);
        
        JButton btn=new JButton("Order");
        JLabel aa=new JLabel(" ");
        
        
        btn.addActionListener(e->{
        
            int sum;
            
         String summary;
         
         if(small.isSelected()){
             sum=100;
             summary="Small";
             
         }else if(medium.isSelected()){
             sum=130;
             summary="Medium";
         }else{
             sum=160;
             summary="Large";
         }
            String size=(String)cBox.getSelectedItem();
            
            if(size.equals("Chees-filled +20TL")){
                sum+=20;
            }
             
            if(extra.isSelected()){
                sum+=10;
                summary+=", Mushroom";
            }else if(extraa.isSelected()){
                sum+=10;
                summary+=", Olivies";
            }else{
                sum+=20;
                summary+=" Sausage";
            }
            
            
            aa.setText(summary+ " Total price: "+sum+" TL");
            
            
        });
        
        panel.add(pizzaSize);
        panel.add(small);
        panel.add(medium);
        panel.add(large);
        panel.add(c);
        panel.add(cBox);
        panel.add(extra);
        panel.add(extraa);
        panel.add(extraaa);
        panel.add(quantity);
        panel.add(a);
        panel.add(btn);
        panel.add(aa);
        
        frame.add(panel);
        frame.setSize(420,350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
