/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package jdbcdemo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
/**
 *
 * @author fazz
 */
public class Jdbcdemo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        updaterecords();
        
       
        // TODO code application logic here
    }
    
    public static void readrecords() throws Exception{
    String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String username="root";
        String password="2426";
        String query = "select * from employee";
        
        Connection con = DriverManager.getConnection(url,username,password);
        Statement st =  (Statement) con.createStatement();
        ResultSet  rs = st.executeQuery(query);
        
        while(rs.next()){
        System.out.println("Id is :"+ rs.getInt(1));
        System.out.println("name is :"+ rs.getString(2));
        System.out.println("Salary is :"+ rs.getInt(3));
        }
        
        con.close();
    }                
    public static void insertrecords() throws Exception{
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String username="root";
        String password="2426";

        String query = "insert into employee values(5,'Riya',25000)";
        
        Connection con = DriverManager.getConnection(url,username,password);
        Statement st = con.createStatement();
        int rows = st.executeUpdate(query);
        
        System.out.println("Number of rows affected:"+rows);
        
         con.close();
         }
    public static void deleterecords() throws Exception{
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String username="root";
        String password="2426";
        int id=5;
        String query = "delete from employee where emp_id="+id;
        
        Connection con = DriverManager.getConnection(url,username,password);
        Statement st = con.createStatement();
        int rows = st.executeUpdate(query);
        
        System.out.println("Number of rows affected:"+rows);
        
         con.close();
         }
     public static void updaterecords() throws Exception{
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String username="root";
        String password="2426";

        String query = "update employee set salary=15000 where emp_id=1";
        
        Connection con = DriverManager.getConnection(url,username,password);
        Statement st = con.createStatement();
        int rows = st.executeUpdate(query);
        
        System.out.println("Number of rows affected:"+rows);
        
         con.close();
         }
    public static void insertvarpst() throws Exception{
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String username="root";
        String password="2426";
        int id=6;
        String name="varun";
        int salary = 35000;
        String query = "insert into employee values(?,?,?);";
        
        Connection con = DriverManager.getConnection(url,username,password);
        PreparedStatement pst = con.prepareStatement(query);
        pst.setInt(1, id);
        pst.setString(2, name);
        pst.setInt(3,salary);
        int rows = pst.executeUpdate();
        
        System.out.println("Number of rows affected:"+rows);
        
         con.close();
         }
    }                
                
 
