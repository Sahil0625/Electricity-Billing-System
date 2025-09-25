

package plane_2d_game;
import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.awt.event.*;


public class NewCustomer extends Frame implements ActionListener {
    JButton cancel,next;
    JTextField scustomername,saddress,scity,sstate,semail,sphone;
    JLabel smeterno;
    NewCustomer(){
        setSize(700,500);
        setLocation(400,100);
        
        JPanel p = new JPanel();
        p.setLayout(null);
        p.setBackground(new Color(173,216,230));
        add(p);
        
        JLabel heading = new JLabel("New Customer");
        heading.setBounds(330,20,200,20);
        heading.setFont(new Font("Tahoma",Font.PLAIN,18));
        p.add(heading);
        
        JLabel customername = new JLabel("Customer Name");
        customername.setBounds(250,70,200,28);
        p.add(customername);
        
        scustomername = new JTextField();
        scustomername.setBounds(400, 70, 200, 27);
        p.add(scustomername);
        
        JLabel meterno = new JLabel("Meter No");
        meterno.setBounds(250,110,200,28);
        p.add(meterno);
        
        smeterno = new JLabel("");
        smeterno.setBounds(400, 110, 300, 27);
        p.add(smeterno);
        
        Random ran = new Random();
        long number = ran.nextLong() % 1000000;
        smeterno.setText(""+ Math.abs(number));
        
        JLabel address = new JLabel("Address");
        address.setBounds(250,150,200,28);
        p.add(address);
        
        saddress = new JTextField();
        saddress.setBounds(400, 150, 200, 27);
        p.add(saddress);
        
        JLabel city = new JLabel("City");
        city.setBounds(250,190,200,28);
        p.add(city);
        
        scity = new JTextField();
        scity.setBounds(400, 190, 200, 27);
        p.add(scity);
        
        JLabel state = new JLabel("State");
        state.setBounds(250,230,200,28);
        p.add(state);
        
        sstate = new JTextField();
        sstate.setBounds(400, 230, 200, 27);
        p.add(sstate);
       
        JLabel email = new JLabel("Email");
        email.setBounds(250,270,200,28);
        p.add(email);
        
        semail = new JTextField();
        semail.setBounds(400, 270, 200, 27);
        p.add(semail);
        
        JLabel phone = new JLabel("Phone Number");
        phone.setBounds(250,310,200,28);
        p.add(phone);
        
        sphone = new JTextField();
        sphone.setBounds(400, 310, 200, 27);
        p.add(sphone);
        
        next = new JButton("Next");
        next.setBounds(280,370,100,30);
        next.addActionListener(this);
        p.add(next);
        
        cancel = new JButton("Cancel");
        cancel.setBounds(440,370,100,30);
       // cancel.setBackground(Color.red);
      //  cancel.setForeground(Color.Black);
        cancel.addActionListener(this);
        p.add(cancel);
        
        
   /*    setLayout(new BorderLayout());
        add(p,"Center");
        
        ImageIcon i7 = new ImageIcon(ClassLoader.getSystemResource("icon/hiconl.jpg"));
        Image i8 = i7.getImage().getScaledInstance(150, 300, Image.SCALE_DEFAULT);
        ImageIcon i9 =  new ImageIcon(i8);
        JLabel image = new JLabel(i9);
        image.setBounds(0, 0, 270, 300);
        add(image,"West");
      */ 
      
        setVisible(true);
    }
     
    public void actionPerformed(ActionEvent e){
    if(e.getSource()==next){
   
       String mcustomername = scustomername.getText();
       String maddress = saddress.getText();
       String mcity = scity.getText();
       String mstate = sstate.getText();
       String memail = semail.getText();
       String mphone = sphone.getText();
       String mmeterno = smeterno.getText();
        
       try{
           Conn c = new Conn();
           String query1 = "insert into customer values('"+mcustomername+"','"+mmeterno+"','"+maddress+"','"+mcity+"','"+mstate+"','"+memail+"','"+mphone+"')";
           String query2 = "insert into login values('"+mmeterno+"','','"+mcustomername+"','','')";
           c.s.executeUpdate(query1);
           c.s.executeUpdate(query2);
           JOptionPane.showMessageDialog(null,"Customer Detalils added successfully");
           setVisible(false);
           
           new Meter(mmeterno);
           
       } catch(Exception c){
          c.printStackTrace();
       }
       
        
    } else if(e.getSource()==cancel){
        setVisible(false);
     }
    }
    
    public static void main(String[]args){
        new NewCustomer();
    }
}

