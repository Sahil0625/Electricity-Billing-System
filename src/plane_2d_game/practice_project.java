
package plane_2d_game;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import javax.swing.*;

public class practice_project extends JFrame{
    practice_project(){
    setLayout(new FlowLayout());
           
   ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/elect1.jpg"));
   Image i2 = i1.getImage().getScaledInstance(1550, 850, Image.SCALE_DEFAULT);
   ImageIcon i3 = new ImageIcon(i2);
   JLabel image = new JLabel(i3);
   add(image);
   
  JMenuBar mb = new JMenuBar();
  setJMenuBar(mb);
         
  JMenu master = new JMenu("Master");
  master.setForeground(Color.blue);
  mb.add(master);
  
  JMenuItem custumer = new JMenuItem("New Custumer");
  custumer.setFont(new Font("Monospaced",Font.PLAIN,12));
  custumer.setBackground(Color.WHITE);
  ImageIcon icon1 = new ImageIcon(ClassLoader.getSystemResource("icon/icon1.png"));
  Image image1 = icon1.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
  master.add(custumer);
  custumer.setIcon(new ImageIcon(image1));
          custumer.setMnemonic('D');
         custumer.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_D,ActionEvent.CTRL_MASK));
         master.add(custumer);
         
         JMenuItem customerdetails = new JMenuItem("Customer Details");
         customerdetails.setFont(new Font("Monospaced",Font.PLAIN,12));
         customerdetails.setBackground(Color.WHITE);
         ImageIcon icon2 = new ImageIcon(ClassLoader.getSystemResource("icon/icon2.png"));
         Image image2 = icon2.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
         customerdetails.setIcon(new ImageIcon(image2));
         customerdetails.setMnemonic('M');
         customerdetails.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_M,ActionEvent.CTRL_MASK));
         master.add(customerdetails);
         
         JMenuItem depositdetails   = new JMenuItem("Deposit Details");
         depositdetails.setFont(new Font("Monospaced",Font.PLAIN,12));
         depositdetails.setBackground(Color.WHITE);
         ImageIcon icon3 = new ImageIcon(ClassLoader.getSystemResource("icon/icon3.png"));
         Image image3 = icon3.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
         depositdetails.setIcon(new ImageIcon(image3));
         depositdetails.setMnemonic('C');
         depositdetails.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C,ActionEvent.CTRL_MASK));
         master.add(depositdetails);
         
         JMenuItem calculatebill = new JMenuItem("Clculatebill");
         customerdetails.setFont(new Font("Monospaced",Font.PLAIN,12));
         customerdetails.setBackground(Color.WHITE);
         ImageIcon icon4 = new ImageIcon(ClassLoader.getSystemResource("icon/icon4.png"));
         Image image4 = icon4.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
         calculatebill.setIcon(new ImageIcon(image4));
         calculatebill.setMnemonic('A');
         calculatebill.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A,ActionEvent.CTRL_MASK));
         master.add(calculatebill);
         
        
         JMenu info = new JMenu("Infomation");
         info.setForeground(Color.red);
         mb.add(info);
         
         JMenuItem updateinformation = new JMenuItem("Update Information");
         updateinformation.setFont(new Font("Monospaced",Font.PLAIN,12));
         updateinformation.setBackground(Color.WHITE);
         ImageIcon icon5 = new ImageIcon(ClassLoader.getSystemResource("icon/icon5.png"));
         Image image5 = icon5.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
         updateinformation.setIcon(new ImageIcon(image5));
         updateinformation.setMnemonic('P');
         updateinformation.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_P,ActionEvent.CTRL_MASK));
         info.add(updateinformation);
         
         JMenuItem viewinformation = new JMenuItem("View Information");
         viewinformation.setFont(new Font("Monospaced",Font.PLAIN,12));
         viewinformation.setBackground(Color.WHITE);
         ImageIcon icon6 = new ImageIcon(ClassLoader.getSystemResource("icon/icon6.png"));
         Image image6 = icon6.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
         viewinformation.setIcon(new ImageIcon(image6));
         viewinformation.setMnemonic('L');
         viewinformation.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_L,ActionEvent.CTRL_MASK));
         info.add(viewinformation);
         
         
         JMenu user = new JMenu("User");
         user.setForeground(Color.blue);
         mb.add(user);
        
         JMenuItem paybill = new JMenuItem("Pay Bill");
         paybill.setFont(new Font("Monospaced",Font.PLAIN,12));
         paybill.setBackground(Color.WHITE);
         ImageIcon icon7 = new ImageIcon(ClassLoader.getSystemResource("icon/icon7.png"));
         Image image7 = icon7.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
         paybill.setIcon(new ImageIcon(image7));
         paybill.setMnemonic('R');
         paybill.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_R,ActionEvent.CTRL_MASK));
         user.add(paybill);
         
         JMenuItem billdetails = new JMenuItem("Bill Details");
         billdetails.setFont(new Font("Monospaced",Font.PLAIN,12));
         billdetails.setBackground(Color.WHITE);
         ImageIcon icon8 = new ImageIcon(ClassLoader.getSystemResource("icon/icon8.png"));
         Image image8 = icon8.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
         billdetails.setIcon(new ImageIcon(image8));
         billdetails.setMnemonic('B');
         billdetails.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_B,ActionEvent.CTRL_MASK));
         user.add(billdetails);
         
         
         JMenu report = new JMenu("Report");
         report.setForeground(Color.red);
         mb.add(report);
         
         JMenuItem generatebills = new JMenuItem("Generate Bills");
         generatebills.setFont(new Font("Monospaced",Font.PLAIN,12));
         generatebills.setBackground(Color.WHITE);
         ImageIcon icon9 = new ImageIcon(ClassLoader.getSystemResource("icon/icon9.png"));
         Image image9 = icon9.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
         generatebills.setIcon(new ImageIcon(image9));
         generatebills.setMnemonic('G');
         generatebills.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_G,ActionEvent.CTRL_MASK));
         report.add(generatebills);
         
         
         JMenu utility = new JMenu("Ulility");
         utility.setForeground(Color.blue);
         mb.add(utility);
         
         JMenuItem noteped = new JMenuItem("Noteped");
         noteped.setFont(new Font("Monospaced",Font.PLAIN,12));
         noteped.setBackground(Color.WHITE);
         ImageIcon icon10 = new ImageIcon(ClassLoader.getSystemResource("icon/icon6.png"));
         Image image10 = icon10.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
         noteped.setIcon(new ImageIcon(image10));
         noteped.setMnemonic('N');
         noteped.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N,ActionEvent.CTRL_MASK));
         utility.add(noteped);
         
         JMenuItem calculater = new JMenuItem("Calculater");
         calculater.setFont(new Font("Monospaced",Font.PLAIN,12));
         calculater.setBackground(Color.WHITE);
         ImageIcon icon11 = new ImageIcon(ClassLoader.getSystemResource("icon/icon9.png"));
         Image image11 = icon11.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
         calculater.setIcon(new ImageIcon(image11));
         calculater.setMnemonic('C');
         calculater.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C,ActionEvent.CTRL_MASK));
         utility.add(calculater);
         
         
         JMenu mexit = new JMenu("Exit");
         mexit.setForeground(Color.red);
         mb.add(mexit);
         
         JMenuItem exit= new JMenuItem("Exit");
         exit.setFont(new Font("Monospaced",Font.PLAIN,12));
         exit.setBackground(Color.WHITE);
         ImageIcon icon12 = new ImageIcon(ClassLoader.getSystemResource("icon/icon11.png"));
         Image image12 = icon12.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
         exit.setIcon(new ImageIcon(image12));
         exit.setMnemonic('E');
         exit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_E,ActionEvent.CTRL_MASK));
         mexit.add(exit);
        
      
   setExtendedState(JFrame.MAXIMIZED_BOTH); 
   setVisible(true);     
   
    }
   public static void main(String[]args){
      new practice_project();
   } 
}
