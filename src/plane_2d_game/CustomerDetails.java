
package plane_2d_game;
import java.awt.*;
import javax.swing.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;

public class CustomerDetails extends JFrame implements ActionListener{
     JTable table;
    JButton print;
    CustomerDetails(){
      super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      table = new JTable();
        
        try{
           Conn c = new Conn();
           ResultSet rs = c.s.executeQuery("select*from customer");
           table.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e){
            e.printStackTrace();
        }
        
        JScrollPane sp = new JScrollPane(table);
        add(sp);

        print = new JButton("Print");
        print.addActionListener(this);
        add(print,"South");
         
        setLocation(200,150);
        setSize(1200,650);
        setVisible(true);
    }
    
     public void actionPerformed(ActionEvent e) {
         
        if(e.getSource()==print){
            try{
                table.print();
            }catch(Exception ep){
                ep.printStackTrace();
            }
        }
    }
    
     public static void main(String[]args){
       new CustomerDetails();
    }
    
}
