/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package BusResv;
import java.sql.*;


/**
 *
 * @author fazz
 */
public class BusDAO {
    public void displayBusInfo() throws SQLException{
        String query = "select * from bus";
        Connection con = DBconnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);
        while(rs.next()){
            System.out.println("Bus No:"+rs.getInt(1));
            if(rs.getInt(2)==0)
                System.out.println("AC: NO");
            else
                System.out.println("AC: YES");
            System.out.println("Capacity:"+rs.getInt(3));
        }
        System.out.println("---------------------------------");
        
    }
    public int getCapacity(int id) throws SQLException{
          String query = "select capacity from bus where id="+id;
          Connection con = DBconnection.getConnection();
          Statement st = con.createStatement();
          ResultSet rs = st.executeQuery(query);
          rs.next();
          return rs.getInt(1);
    }    
}
