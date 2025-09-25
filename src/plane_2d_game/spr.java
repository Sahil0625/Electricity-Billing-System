
package plane_2d_game;

 import java.awt.*;
import javax.swing.*;
public class spr extends Frame{
    spr(){
         ImageIcon i7 = new ImageIcon(ClassLoader.getSystemResource("icon/second.jpg"));
        Image i8 = i7.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon i9 =  new ImageIcon(i8);
        JLabel image = new JLabel(i9);
        image.setBounds(0, 0, 270, 300);
        add(image);
        
        setSize(640,300);
        setLocation(400,200);
        setVisible(true);
    }
    public static void main(String[]args){
       new spr();
    }
}
