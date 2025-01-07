/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package BusResv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author fazz
 */
public class DBconnection {
    private static final String url = "jdbc:mysql://localhost:3306/busresv";
    private static final String username = "root";
    private static final String password ="2426";
    
    public static Connection getConnection()throws SQLException{
        return DriverManager.getConnection(url,username,password);
    }
    
    
}
