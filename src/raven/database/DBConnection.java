package raven.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author Berlene
 */
public class DBConnection {
    private static final String username="root";
    private static final String password="Cats1224!";
    private static final String dataConn="jdbc:mysql://localhost:3306/ecommerce_db";
    
    public Connection establishConnection() throws Exception {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
                
            Connection sqlConn = DriverManager.getConnection(dataConn, username, password);
            System.out.println("Connected!");
            return sqlConn;
        } catch (Exception e) {
            System.out.println(e);
        }
          
        return null;
    }
    
    public ResultSet retrieveData(String query) throws Exception {
        try {
            Connection conn = establishConnection();
            PreparedStatement pst = conn.prepareStatement(query);
            
            return pst.executeQuery();
        } catch (Exception e) {
            System.out.println(e);
        }
        
        return null;
    }
    
    public void cudData(String query) {
        try {
            Connection conn = establishConnection();
            PreparedStatement pst = conn.prepareStatement(query);

            pst.executeQuery();
        } catch (Exception e) {
            System.out.println(e);
        }
        
    }
}
