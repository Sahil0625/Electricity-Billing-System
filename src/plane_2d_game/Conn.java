
package plane_2d_game;
import java.sql.*; 

public class Conn {
    Connection c;
    Statement s;  
    Conn(){
   try{
       
       String Url = ("jdbc:sqlserver://DESKTOP-F00JI0I\\SQLEXPRESS;databaseName=dtls;integratedSecurity=true;encrypt=true;trustServerCertificate=true");
       
       
       c = DriverManager.getConnection(Url);
       s = c.createStatement();
       System.out.println("Connection done");
       
       
    }  catch(Exception e){
        System.out.println("Connection failed");
        e.printStackTrace();
   }
    }
    public static void main(String[]args){
     new Conn();
    }
}
