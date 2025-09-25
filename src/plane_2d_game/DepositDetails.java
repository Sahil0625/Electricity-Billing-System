
package plane_2d_game;
import java.awt.*;
import javax.swing.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;

public class DepositDetails extends JFrame implements ActionListener{
    Choice meternumber,month ;
    JTable table;
    JButton search,print;
    DepositDetails(){
       setLayout(null);
      getContentPane().setBackground(Color.WHITE);
        
        JLabel ameternumber = new JLabel("Search BY Meter Number");
        ameternumber.setBounds(20,20,150,20);
        add(ameternumber); 
      
        meternumber = new Choice();
        meternumber.setBounds(180, 20, 150, 20);
        
        try{
        Conn c= new Conn();
        ResultSet rs = c.s.executeQuery("select * from customer");
        while(rs.next()){
        meternumber.add(rs.getString("meter_no"));   
        }          
        }catch(Exception ex){
            ex.printStackTrace();
        }         
        add(meternumber);
      
        
        JLabel amonth = new JLabel("Search BY Month");
        amonth.setBounds(400,20,100,20);
        add(amonth); 
      
        month = new Choice();
        month.setBounds(520, 20, 150, 20);
                   
        add(month);
      
        table = new JTable();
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
        try{
           Conn c = new Conn();
           ResultSet rs = c.s.executeQuery("select*from bill");
           table.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e){
            e.printStackTrace();
        }
        
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(0,100,700,600);
        add(sp);
        
        search = new JButton("Search");
        search.setBounds(20,70,80,20);
        search.addActionListener(this);
        add(search);
        
        print = new JButton("Print");
        print.setBounds(120,70,80,20);
        print.addActionListener(this);
        add(print);
        
        setLocation(400,100);
        setSize(700,700);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==search){        
        String query = "Select * from bill where meter_no = '"+meternumber.getSelectedItem()+"' and month = '"+month.getSelectedItem()+"'";
        
        try{
            Conn c = new Conn();
            ResultSet rs =  c.s.executeQuery(query);
            table.setModel(DbUtils.resultSetToTableModel(rs));
     
            }catch(Exception op){
            op.printStackTrace();
        } 
            
        } else if(e.getSource()==print){
            try{
                table.print();
            }catch(Exception ep){
                ep.printStackTrace();
            }
        }
    }
    
    public static void main(String[]args){
       new DepositDetails();
    }

}
