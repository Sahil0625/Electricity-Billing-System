package plane_2d_game;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import java.awt.event.*;

public class Paytm extends Frame implements ActionListener {

    String meter;
    JButton back;

    Paytm(String meter) {
        this.meter = meter;

        setExtendedState(Frame.MAXIMIZED_BOTH);

        JEditorPane j = new JEditorPane();
        j.setEditable(false);

        try {
            j.setPage("https://paytm.com/online-payments");

        } catch (Exception ex) {
            j.setContentType("text/html");
            j.setText("<html>Could not load<html>");
            ex.printStackTrace();
        }

        JScrollPane pane = new JScrollPane(j);
        add(pane);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(1200, 50, 120, 35);
        back.addActionListener(this);
        j.add(back);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == back) {
            setVisible(false);
            new PayBill(meter);
        }
    }

    public static void main(String[] args) {
        new Paytm("");
    }

}
