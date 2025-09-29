

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author CL3-PC28
 */
public class ConnectMsAccess {

    public static Connection conn()
    {
    try
    {
        String url =
                "jdbc:ucanaccess://C://Users//CL3-PC28//Documents/dbnikent.accdb";
                Connection conn = DriverManager.getConnection(url);
                return conn;
    }
    catch (SQLException e)
    {
    JOptionPane.showMessageDialog(null, e);
    }
    return null;
    }
            
    public static void main(String args[]) {
        // TODO code application logic here
    }
}
