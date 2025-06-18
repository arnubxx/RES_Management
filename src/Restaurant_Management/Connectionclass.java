package Restaurant_Management;

import java.sql.*;


public class Connectionclass {
    
    Connection con;
    Statement stm;
    
    Connectionclass()
    {
        try
        {
       Class.forName("com.mysql.cj.jdbc.Driver");
       con=DriverManager.getConnection("jdbc:mysql://localhost:3306/rms","root","Arnubdatta");
       stm=con.createStatement();
        } 
        catch(Exception ex){
        ex.printStackTrace();
        }
    }
    public static void main(String[] args){
    new Connectionclass();
    }
    
}
