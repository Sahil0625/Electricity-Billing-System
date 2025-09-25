
package plane_2d_game;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class signup extends Frame implements ActionListener{
    
    JButton Create,Back;
    Choice accountType;
    JTextField meter,username,name,password;
    
    signup(){
        super("Signup page");
        
        setLayout(null);
        
      
        JLabel ibaccountType = new JLabel("Create Account As");
        ibaccountType.setBounds(20,50,130,20);
        add(ibaccountType);
        
        accountType = new Choice();
        accountType.add("Admin");
        accountType.add("Customer");
        accountType.setBounds(150,50,118,23);
        add(accountType);
    
        
        JLabel ibmeter = new  JLabel("Meter Number");
        ibmeter.setBounds(25,90,130,20);
        setVisible(false);
        add(ibmeter);
        
        meter = new JTextField();
        meter.setBounds(130,90,140,25);
        setVisible(false);
        add(meter);
        
        
        JLabel ibusername = new JLabel("Username");
        ibusername.setBounds(25,125,130,20);
        add(ibusername);
        
        username = new JTextField();
        username.setBounds(130,125,140,25);
        add(username);
        
        JLabel ibname = new JLabel("Name");
        ibname.setBounds(25,162,130,20);
        add(ibname);
        
        name = new JTextField();
        name.setBounds(130,162,140,25);
        add(name);
        
        meter.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                
            }

            @Override
            public void focusLost(FocusEvent e) {
               try{
                   Conn c = new Conn();
                   ResultSet rs = c.s.executeQuery("select * from login where metor_no ='"+meter.getText()+"'");
                   while(rs.next()){
                       name.setText(rs.getString("name"));
                   }
               }catch(Exception ex){
                   ex.printStackTrace();
               }
            }
       
        });
        
        JLabel ibpassword = new JLabel("Password");
        ibpassword.setBounds(25,200,130,20);
        add(ibpassword);
        
        password = new JTextField();
        password.setBounds(130,200,140,25);
        add(password);
        
        Create = new JButton("Create");
        Create.setBounds(40,260,110,25);
        Create.addActionListener(this);
        add(Create);
        
        Back = new JButton("Back");
        Back.setBounds(165,260,110,25);
        Back.addActionListener(this);
        add(Back);
        
        ImageIcon i7 = new ImageIcon(ClassLoader.getSystemResource("icon/signupImage.png"));
        Image i8 = i7.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon i9 =  new ImageIcon(i8);
        JLabel image = new JLabel(i9);
        image.setBounds(0, 0, 950, 350);
        add(image);
        
        setSize(650,350);
        setLocation(450,150);
        setVisible(true);
        
        
        accountType.addItemListener(new ItemListener() {
          public void itemStateChanged(ItemEvent e) {
              String user = accountType.getSelectedItem();
              if(user.equals("Customer")){
                  ibmeter.setVisible(true);
                   meter.setVisible(true);
                   name.setEditable(false);
              } else{
                  ibmeter.setVisible(false);
                   meter.setVisible(false);
                   name.setEditable(true);
              }
            }
         });

    }
    
    public void  actionPerformed(ActionEvent ac){
        if(ac.getSource()==Create){
          
           String stype = accountType.getSelectedItem();
           String susername =  username.getText();
           String sname =  name.getText();
           String spassword =  password.getText();
           String smeter =  meter.getText();
           
           try{
              Conn c = new Conn();
               String query = null;
               if(stype.equals("Admin")){
                    query ="insert into login values('"+smeter+"','"+susername+"','"+sname+"','"+spassword+"','"+stype+"')";
               } else{
                   query = "update login set username ='"+susername+"', password ='"+spassword+"',usr='"+stype+"' where metor_no= '"+smeter+"'";
               }     
               c.s.executeUpdate(query);
               JOptionPane.showMessageDialog(null,"Account Created successfully");
               setVisible(false);
               new Login();
               
           }catch(Exception e){
               e.printStackTrace();
           }
            
        } else if(ac.getSource()==Back){
            setVisible(false);
        }
    }
    
    public static void main(String[]args){
     new signup();
    }

    }

 

