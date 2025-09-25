
package plane_2d_game;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class CalculateBaill extends JFrame implements ActionListener{
    JButton next,cancel;
    Choice smeterno,smonth;
    JTextField sunit;
    JLabel saddress,scustomername;
    CalculateBaill (){
        setSize(600,400);
        setLocation(400,100);
        
        JPanel p = new JPanel();
        p.setLayout(null);
        p.setBackground(new Color(173,216,230));
        add(p);
        
        JLabel heading = new JLabel("Calculate Electricity bill");
        heading.setBounds(220,20,200,20);
        heading.setFont(new Font("Tahoma",Font.PLAIN,18));
        p.add(heading);
        
        JLabel meterno = new JLabel("Meter No");
        meterno.setBounds(200,70,100,28);
        p.add(meterno);
        
        smeterno = new Choice();
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from customer");
            while (rs.next()) {
                smeterno.add(rs.getString("meter_no"));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        smeterno.setBounds(350, 70, 200, 30);
        p.add(smeterno);
        
        
        
        JLabel customername = new JLabel("Customer Name");
        customername.setBounds(200,110,200,28);
        p.add(customername);
        
        scustomername = new JLabel();
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("Select * from customer where meter_no = '" + smeterno.getSelectedItem() + "'");
            while (rs.next()) {
                scustomername.setText(rs.getString("name"));
            }
        } catch (Exception ep) {
            ep.printStackTrace();
        }     
        
        smeterno.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                try {
                    Conn c = new Conn();
                    ResultSet rs = c.s.executeQuery("Select * from customer where meter_no = '" + smeterno.getSelectedItem() + "'");
                    while (rs.next()) {
                        scustomername.setText(rs.getString("name"));
                    }
                } catch (Exception ep) {
                    ep.printStackTrace();
                }
            }
        }
        );
        scustomername.setBounds(350, 110, 200, 27);
        p.add(scustomername);
         
        
        
        JLabel address = new JLabel("Address");
        address.setBounds(200,150,200,28);
        p.add(address);
        
        saddress = new JLabel();
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("Select * from customer where meter_no = '" + smeterno.getSelectedItem() + "'");
            while (rs.next()) {
                saddress.setText(rs.getString("address"));
            }
        } catch (Exception ep) {
            ep.printStackTrace();
        }

        smeterno.addItemListener(new ItemListener() {
           public void itemStateChanged(ItemEvent e) {
                try {
                    Conn c = new Conn();
                    ResultSet rs = c.s.executeQuery("Select * from customer where meter_no = '" + smeterno.getSelectedItem() + "'");
                    while (rs.next()) {
                        saddress.setText(rs.getString("address"));
                    }
                } catch (Exception ep) {
                    ep.printStackTrace();
                }
            }
        }
        );
        saddress.setBounds(350, 150, 200, 27);
        p.add(saddress);
        

        JLabel unit = new JLabel("Unit Cunsumed");
        unit.setBounds(200,190,200,28);
        p.add(unit);
        
        sunit = new JTextField();
        sunit.setBounds(350, 190, 200, 27);
        p.add(sunit);
        
        
        JLabel month = new JLabel("Month");
        month.setBounds(200,230,100,28);
        p.add(month);
        
        smonth= new Choice();
        smonth.add("January");
        smonth.add("Fabruary");
        smonth.add("March");
        smonth.add("April");
        smonth.add("May");
        smonth.add("June");
        smonth.add("July");
        smonth.add("Augest");
        smonth.add("Sapt");
        smonth.add("Oct");
        smonth.add("Nov");
        smonth.add("Dec");
        
        smonth.setBounds(350, 230, 200, 70);
        p.add(smonth);
        
        
        next = new JButton("Next");
        next.setBounds(230,300,100,30);
        next.addActionListener(this);
        p.add(next);
        
        cancel = new JButton("Cancel");
        cancel.setBounds(400,300,100,30);
        cancel.addActionListener(this);
         p.add(cancel);
        
       setVisible(true);
    }
       public void actionPerformed(ActionEvent e) {
        if (e.getSource() == next) {
            String asmeterno = smeterno.getSelectedItem();
            String asunit = sunit.getText();
            String asmonth = smonth.getSelectedItem();

          int totelbill = 0;
            int unit_consumed = Integer.parseInt(asunit);
            String query = "select * from tax";
            try {
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery(query);

                while (rs.next()) {
                    totelbill += unit_consumed * Integer.parseInt(rs.getString("Cost_per_Unit"));
                    totelbill += Integer.parseInt(rs.getString("meter_rent"));
                    totelbill += Integer.parseInt(rs.getString("service_charge"));
                    totelbill += Integer.parseInt(rs.getString("service_tax"));
                    totelbill += Integer.parseInt(rs.getString("swacch_bharat_charge"));
                    totelbill += Integer.parseInt(rs.getString("fixed_tax"));
                }
            } catch (Exception ep) {
                ep.printStackTrace();
            }
         
            String query2 = "insert into bill values('" + asmeterno + "','" + asmonth + "','" + asunit + "','"+totelbill+"','Not paid')";

            try {
                Conn c = new Conn();
                c.s.executeUpdate(query2);
                JOptionPane.showMessageDialog(null, "Customer bill updated Successfully");
                setVisible(false);
            } catch (Exception op) {
                op.printStackTrace();
            }

        } else if (e.getSource() == cancel) {
            setVisible(false);
        }

    }
    public static void main(String[]args){
       new CalculateBaill();
    } 

 
}
