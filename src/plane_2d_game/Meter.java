package plane_2d_game;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Meter extends Frame implements ActionListener {
    JButton submit;
    String meterno;
    Choice meterlocation,metertype,phasecode,billtype;
     Meter(String meterno){ 
     this.meterno = meterno; 
        setSize(700,500);
        setLocation(400,100);
        
        
        JPanel p = new JPanel();
        p.setLayout(null);
        p.setBackground(new Color(173,216,230));
        add(p);
        
        JLabel Materinfo = new JLabel("Mater Information");
        Materinfo.setBounds(270, 20, 200, 25);
        Materinfo.setFont(new Font("Tahoma",Font.PLAIN,20));
        p.add(Materinfo);
        
        JLabel Meter = new JLabel("Meter Number");
        Meter.setBounds(250,70,120,20);
        Meter.setFont(new Font("Tahoma",Font.PLAIN,15));
        p.add(Meter);
        
        JLabel meter = new JLabel(meterno);
        meter.setBounds(400,70,120,28);
        meter.setFont(new Font("Tahoma",Font.PLAIN,15));
        p.add(meter);
        
        JLabel Meterlocation = new JLabel("Meter Location");
        Meterlocation.setBounds(250,120,120,28);
         Meterlocation.setFont(new Font("Tahoma",Font.PLAIN,15));
        p.add(Meterlocation);
        
        meterlocation = new Choice();
        meterlocation.add("Outside");
        meterlocation.add("Inside");
        meterlocation.setBounds(400, 120, 200, 45);
        meterlocation.setFont(new Font("Tahoma",Font.PLAIN,15));
        p.add(meterlocation);
        
        JLabel Metertype = new JLabel("Meter Type");
        Metertype.setBounds(250,170,120,28);
        Metertype.setFont(new Font("Tahoma",Font.PLAIN,15));
        p.add(Metertype);
        
        metertype = new Choice();
        metertype.add("Electric Meter");
        metertype.add("Solar Meter");
        metertype.add("Smart Meter");        
        metertype.setBounds(400, 170, 200, 30);
        metertype.setFont(new Font("Tahoma",Font.PLAIN,15));
        p.add(metertype);
        
        JLabel Phasecode = new JLabel("Phase Code");
        Phasecode.setBounds(250, 220, 120, 28);
        Phasecode.setFont(new Font("Tahoma",Font.PLAIN,15));
        p.add(Phasecode);
        
        phasecode = new Choice();
        phasecode.add("011");
        phasecode.add("022");
        phasecode.add("033");
        phasecode.add("044");
        phasecode.add("055");
        phasecode.add("066");
        phasecode.add("077");
        phasecode.add("088");
        phasecode.add("099");
        phasecode.setBounds(400, 220, 200, 27);
        phasecode.setFont(new Font("Tahoma",Font.PLAIN,15));
        p.add(phasecode);
        
        JLabel Billtype = new JLabel("Bill Type");
        Billtype.setBounds(250,270,120,28);
        Billtype.setFont(new Font("Tahoma",Font.PLAIN,15));
        p.add(Billtype);
        
        billtype = new Choice();
        billtype.add("Normal");
        billtype.add("Industial");
        billtype.setFont(new Font("Tahoma",Font.PLAIN,15));
        billtype.setBounds(400, 270, 200, 27);
        p.add(billtype);
        
        JLabel days = new JLabel("Days");
        days.setBounds(250, 315, 200, 28);
        days.setFont(new Font("Tahoma",Font.PLAIN,15));
        p.add(days);
        
        JLabel tdays = new JLabel("30 Days");
        tdays.setBounds(400, 315, 200, 28);
        tdays.setFont(new Font("Tahoma",Font.PLAIN,15));
        p.add(tdays);
        
        JLabel Node = new JLabel("Node");
        Node.setBounds(250, 355, 200, 28);
        Node.setFont(new Font("Tahoma",Font.PLAIN,15));
        p.add(Node);
        
        JLabel by = new JLabel("By Default Bill is calculated for 30 days only");
        by.setBounds(400, 355, 220, 28);
        by.setFont(new Font("Tahoma",Font.PLAIN,14));
        p.add(by);
        
        submit = new JButton("Submit");
        submit.setBounds(320,410,110,30);
        submit.addActionListener(this);
        p.add(submit);
        
        setVisible(true);
     }
     
     public void actionPerformed(ActionEvent e) {
        if(e.getSource()==submit){
        
       String smeterno = meterno;
       String smeterlocation = meterlocation.getSelectedItem();
       String mtype = metertype.getSelectedItem();
       String mcode= phasecode.getSelectedItem();
       String mbill = billtype.getSelectedItem();
       String mdays = "30";
          
       String query = "insert into meter_info values('"+smeterno+"','"+smeterlocation+"','"+mtype+"','"+mcode+"','"+mbill+"','"+mdays+"')";
       try{
           Conn c = new Conn();
   
           c.s.executeUpdate(query);
         
           JOptionPane.showMessageDialog(null,"Meter info added successfully");
           setVisible(false);         
       } catch(Exception ex){
           ex.printStackTrace();
       }      
        }   
     }
     
     public static void main(String[]args){
        new Meter("");
}
}