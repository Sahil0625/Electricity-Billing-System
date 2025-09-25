package plane_2d_game;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import java.awt.event.*;

public class GenerateBill extends Frame implements ActionListener {

    Choice month;
    JButton bill;
    String meter;
    JTextArea area;

    GenerateBill(String meter) {
        this.meter = meter;
        setSize(500, 780);
        setLocation(550, 30);

        setLayout(new BorderLayout());

        JPanel panel = new JPanel();

        JLabel heading = new JLabel("Generate Bill");

        JLabel meterno = new JLabel(meter);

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

        area = new JTextArea(50, 15);
        area.setText("\n\n\t---------Click on the--------\n\t Generate Bill Button to get\n\t the bill of the Selected Month");
        area.setFont(new Font("Senserif", Font.ITALIC, 18));

        JScrollPane pane = new JScrollPane(area);

        bill = new JButton("Generate Bill");
        bill.addActionListener(this);

        panel.add(heading);
        panel.add(meterno);
        panel.add(month);
        add(panel, "North");
        add(pane, "Center");
        add(bill, "South");

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bill) {
            try {
                Conn c = new Conn();

                String smonth = month.getSelectedItem();

                area.setText("\tReliance Power Limited\n    ELECTRICITY BILL GENERATED FOR THE MONTH \n\t   OF " + smonth + ",2022\n\n");
                
                ResultSet rs = c.s.executeQuery("Select * from customer where meter_no = '"+meter+"' ");
                if (rs.next()) {
                    area.append("\n   Customer Name:          " + rs.getString("name"));
                    area.append("\n   Meter Number:             " + rs.getString("meter_no"));
                    area.append("\n   Address:                        " + rs.getString("address"));
                    area.append("\n   City:                               " + rs.getString("city"));
                    area.append("\n   state:                             " + rs.getString("state"));
                    area.append("\n   Email:                            " + rs.getString("email"));
                    area.append("\n   Phone:                          " + rs.getString("phone"));
                    area.append("\n---------------------------------------------------------------------- ");
                    area.append("\n");
                }
                
                rs = c.s.executeQuery("Select * from meter_info where meter_no ='"+meter+"' ");
                if (rs.next()) {
                    area.append("\n   Meter Location  :" + rs.getString("meter_location"));
                    area.append("\n   Meter Type   :" + rs.getString("meter_type"));
                    area.append("\n   Phase_Code              :" + rs.getString("phase_code"));
                    area.append("\n   Bill Type                 :" + rs.getString("bill_type"));
                    area.append("\n   Days                 :" + rs.getString("days"));
                     area.append("\n---------------------------------------------------------------------- ");
                    area.append("\n");
                
                }
             
              rs = c.s.executeQuery("Select * from tax");
                if (rs.next()) {
                    area.append("\n   Cost_Per_Unit:                    "+ rs.getString("Cost_per_Unit"));
                    area.append("\n   Meter_rent:                          " + rs.getString("meter_rent"));
                    area.append("\n   Service_charge:                  " + rs.getString("service_charge"));
                    area.append("\n   Service_tax:                         "+ rs.getString("service_tax"));
                    area.append("\n   Swacch_bharat_charge:    " + rs.getString("swacch_bharat_charge"));
                    area.append("\n   Fixed_Tax:                           "+ rs.getString("fixed_tax"));
                    area.append("\n---------------------------------------------------------------------- ");
                    area.append("\n");
                }
                
                 rs = c.s.executeQuery("Select * from bill where meter_no ='"+meter+"' and month='"+smonth+"' ");
                 if (rs.next()) {
                    area.append("\n   Current Month:                     "+ rs.getString("month"));
                    area.append("\n   Units Consumed:                " + rs.getString("units"));
                    area.append("\n   Totel charges:                     " + rs.getString("totelbill"));
                    area.append("\n---------------------------------------------------------------------- ");
                    area.append("\n---------------------------------------------------------------------- ");
                    area.append("\n");
                    area.append("\n   Totel Payble:                     " + rs.getString("totelbill"));
                    area.append("\n");
                    area.append("\n---------------------------------------------------------------------- ");
                    area.append("\n---------------------------------------------------------------------- ");
                }
                
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new GenerateBill("");
    }

}
