
package plane_2d_game;
        import java.awt.*;
        import javax.swing.*;
        import java.awt.event.*;
        import java.sql.*;

public class Login extends Frame implements ActionListener{
JButton login,cancel,SignUp;
JTextField username,password;
Choice Loggin;
    Login(){
        super("Login Page");
       //    getContontPane().setBackground(Color.RED);

        setLayout(null);
       
        
        

        JLabel name = new JLabel("-> UserName");
        name.setBounds(300,55,100,20);
        add(name);

        username = new JTextField();
        username.setBounds(400,55,150,25);
        add(username);

        JLabel myname = new JLabel("-> Password");
        myname.setBounds(300,95,100,20);
        add(myname);

        password = new JTextField();
        password.setBounds(400, 95, 150,25);
        add(password);

        JLabel toname = new JLabel("-> Loggin in as");
        toname.setBounds(300,135,100,20);
        add(toname);

        Loggin = new Choice();
        Loggin.add("Admin");
        Loggin.add("Customer");
        Loggin.setBounds(400,135,150,30);
        add(Loggin);

        
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/login.png"));
        Image i2 = i1.getImage().getScaledInstance(18, 18, Image.SCALE_DEFAULT);
        login = new JButton("Login",new ImageIcon(i2));
        login.setBounds(330,185,100,25);
        login.addActionListener(this);
        add(login);

        ImageIcon i3 = new ImageIcon(ClassLoader.getSystemResource("icon/cancel.jpg"));
        Image i4 = i3.getImage().getScaledInstance(18, 18, Image.SCALE_DEFAULT);
        cancel = new JButton("Cancel",new ImageIcon(i4));
        cancel.setBounds(450,185,100,25);
        cancel.addActionListener(this);
        add(cancel);

        ImageIcon i5 = new ImageIcon(ClassLoader.getSystemResource("icon/signup.png"));
        Image i6 = i5.getImage().getScaledInstance(18, 18, Image.SCALE_DEFAULT);
        SignUp = new JButton("SignUp",new ImageIcon(i6));
        SignUp.setBounds(385,225,100,25);
        SignUp.addActionListener(this);
        add(SignUp);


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

    public void actionPerformed(ActionEvent ac){
        if(ac.getSource()==login){
            String susername =  username.getText();
           String spassword =  password.getText();
           String user =  Loggin.getSelectedItem();
            
           try{
               Conn c = new Conn();
               String query = "Select * from login where username = '"+susername+"' and password = '"+spassword+"'and usr ='"+user+"'";
              
               ResultSet rs = c.s.executeQuery(query);
               
               if(rs.next()){
                   String meter = rs.getString("metor_no");
                   setVisible(false);
                   new Project(user,meter);
               } else{
               JOptionPane.showMessageDialog(null, "Invalid Login");
               username.setText("");
               password.setText("");
               
               }
               
           } catch(Exception e){
               e.printStackTrace();
           }
           
        } else if(ac.getSource()==cancel){
            setVisible(false);
            
        } else if(ac.getSource()==SignUp){
          //  setVisible(false);
            new signup();
            
        }
    }

    public static void main(String[]args){
        new Login();
    }
}



/* 29;00 */