
package plane_2d_game;
import java.awt.*;
import javax.swing.*;
import java.sql.*;
import java.awt.event.*;

public class UpdateInformation extends Frame implements ActionListener{
    JButton update,cancel;
    JTextField address, city,state,email,phone;
    String meter;
    JLabel name;
    UpdateInformation(String meter){
        this.meter = meter;
        
        setSize(1050,450);
        setLocation(300,150);   
        setLayout(null);
        
        JLabel heading = new JLabel("UPDATE CUSTOMER INFORMATION");
        heading.setBounds(70,25,500,40);
        heading.setFont(new Font("Tahoma",Font.PLAIN,20));
        add(heading); 
        
        JLabel lbname = new JLabel("Name");
        lbname.setBounds(70,100,100,20);
        add(lbname); 
        
        name = new JLabel();
        name.setBounds(250,100,200,28);
        add(name); 
        
        JLabel lbmeternumber = new JLabel("Meter Number");
        lbmeternumber.setBounds(70,140,100,20);
        add(lbmeternumber); 
        
        JLabel meternumber = new JLabel();
        meternumber.setBounds(250,140,200,28);
        add(meternumber); 
        
        JLabel lbaddress = new JLabel("Address");
        lbaddress.setBounds(70,180,100,20);
        add(lbaddress); 
        
        address = new JTextField();
        address.setBounds(250,180,200,28);
        add(address);
        
        JLabel lbcity = new JLabel("City");
        lbcity.setBounds(70,220,100,20);
        add(lbcity); 
        
        city = new JTextField();
        city.setBounds(250,220,200,28);
        add(city);
        
        JLabel lbstate = new JLabel("State");
        lbstate.setBounds(70,260,100,20);
        add(lbstate); 
        
        state = new JTextField();
        state.setBounds(250,260,200,28);
        add(state);
        
        JLabel lbemail = new JLabel("Email");
        lbemail.setBounds(70,300,100,20);
        add(lbemail); 
        
        email = new  JTextField();
        email.setBounds(250,300,200,28);
        add(email);
        
        JLabel lbphone = new JLabel("Phone");
        lbphone.setBounds(70,340,100,20);
        add(lbphone); 
        
        phone = new  JTextField();
        phone.setBounds(250,340,200,28);
        add(phone);
        
        
        try{
            Conn c = new Conn();
             ResultSet rs = c.s.executeQuery("Select * from customer where meter_no = '"+meter+"'");
             while(rs.next()){
                 name.setText(rs.getString("name"));
                 address.setText(rs.getString("address"));
                 city.setText(rs.getString("city"));
                 state.setText(rs.getString("state"));
                 email.setText(rs.getString("email"));
                 phone.setText(rs.getString("phone"));
                 meternumber.setText(rs.getString("meter_no"));
             }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        
        update = new JButton("Update");
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        update.setBounds(120,400,100,28);
        update.addActionListener(this);
        add(update);
        
        cancel = new JButton("Cancel");
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.setBounds(320,400,100,28);
        cancel.addActionListener(this);
        add(cancel);
        
         ImageIcon i7 = new ImageIcon(ClassLoader.getSystemResource("icon/update.jpg"));
        Image i8 = i7.getImage().getScaledInstance(400, 300, Image.SCALE_DEFAULT);
        ImageIcon i9 =  new ImageIcon(i8);
        JLabel image = new JLabel(i9);
        image.setBounds(550, 50, 400, 300);
        add(image);
      
        
        
        setVisible(true);
    }
    public void  actionPerformed(ActionEvent ac){
        if(ac.getSource()==update){
            String saddress = address.getText();
            String scity = city.getText();
            String sstate = state.getText();
            String semail = email.getText();
            String sphone = phone.getText();
          
            try{
             Conn c = new Conn();
             c.s.executeUpdate("update customer set address = '"+saddress+"',city='"+scity+"',state='"+sstate+"',email='"+semail+"',phone='"+sphone+"'where meter_no = '"+meter+"'");
             JOptionPane.showMessageDialog(null,"User Information Update successfully");
             setVisible(false);
              
        }catch(Exception e){
            e.printStackTrace();
        }
            
        } else if(ac.getSource()==cancel){
            setVisible(false);
        }
    }
    
    public static void main(String[]args){
        new UpdateInformation("");
    
        }
}
                
