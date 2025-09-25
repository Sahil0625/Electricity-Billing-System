package plane_2d_game;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import java.awt.event.*;

public class PayBill extends Frame implements ActionListener {

    Choice month;
    JButton pay, back;
    String meter;

    PayBill(String meter) {
        this.meter = meter;
        setSize(900, 600);
        setLocation(300, 150);
        setLayout(null);

        JLabel heading = new JLabel("Electricity Bill");
        heading.setBounds(120, 40, 400, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 24));
        add(heading);

        JLabel lbmeterno = new JLabel("Meter Number");
        lbmeterno.setBounds(70, 120, 100, 20);
        add(lbmeterno);

        JLabel meterno = new JLabel();
        meterno.setBounds(250, 120, 200, 20);
        add(meterno);

        JLabel lbname = new JLabel("Name");
        lbname.setBounds(70, 180, 100, 20);
        add(lbname);

        JLabel name = new JLabel();
        name.setBounds(250, 180, 200, 20);
        add(name);

        JLabel lbmonth = new JLabel("Month");
        lbmonth.setBounds(70, 240, 100, 20);
        add(lbmonth);

        month = new Choice();
        month.add("January");
        month.add("Fabruary");
        month.add("March");
        month.add("April");
        month.add("May");
        month.add("June");
        month.add("July");
        month.add("Augest");
        month.add("Sapt");
        month.add("Oct");
        month.add("Nov");
        month.add("Dec");
        month.setBounds(250, 240, 200, 20);
        add(month);

        JLabel lbunit = new JLabel("Unit");
        lbunit.setBounds(70, 300, 100, 20);
        add(lbunit);

        JLabel unit = new JLabel();
        unit.setBounds(250, 300, 200, 20);
        add(unit);

        JLabel lbtotelbill = new JLabel("Totelbill");
        lbtotelbill.setBounds(70, 360, 100, 20);
        add(lbtotelbill);

        JLabel totelbill = new JLabel();
        totelbill.setBounds(250, 360, 200, 20);
        add(totelbill);

        JLabel lbstatus = new JLabel("Status");
        lbstatus.setBounds(70, 420, 100, 20);
        add(lbstatus);

        JLabel status = new JLabel();
        status.setBounds(250, 420, 200, 20);
        status.setForeground(Color.GREEN);
        add(status);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("Select * from customer where meter_no = '" + meter + "'");
            while (rs.next()) {
                meterno.setText(meter);
                name.setText(rs.getString("name"));
            }

            rs = c.s.executeQuery("Select * from bill  where meter_no = '" + meter + "' AND month='" + month.getSelectedItem() + "'");
            while (rs.next()) {
                unit.setText(rs.getString("units"));
                totelbill.setText(rs.getString("totelbill"));
                status.setText(rs.getString("status"));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        month.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ae) {
                try {
                    Conn c = new Conn();
                    ResultSet rs = c.s.executeQuery("Select * from bill  where meter_no = '" + meter + "' AND month='" + month.getSelectedItem() + "'");
                    while (rs.next()) {
                        unit.setText(rs.getString("units"));
                        totelbill.setText(rs.getString("totelbill"));
                        status.setText(rs.getString("status"));
                    }

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        pay = new JButton("Pay");
        pay.setBackground(Color.BLACK);
        pay.setForeground(Color.WHITE);
        pay.setBounds(100, 490, 120, 28);
        pay.addActionListener(this);
        add(pay);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(280, 490, 120, 28);
        back.addActionListener(this);
        add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bill.png"));
        Image i2 = i1.getImage().getScaledInstance(600, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(400, 120, 600, 300);
        add(image);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == pay) {

            try {
                Conn c = new Conn();
                c.s.executeUpdate("update bill set status = 'paid' where meter_no = '" + meter + "' AND month='" + month.getSelectedItem() + "'");
                JOptionPane.showMessageDialog(null, "User Information Update successfully");
                setVisible(false);

            } catch (Exception ex) {
                ex.printStackTrace();
            }
            setVisible(false);
            new Paytm(meter);

        } else if (e.getSource() == back) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new PayBill("");
    }

}
