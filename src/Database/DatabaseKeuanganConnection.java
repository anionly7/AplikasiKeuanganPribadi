package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//untuk membuat database
public class DatabaseKeuanganConnection {
    private static final String URL = "jdbc:sqlite:keuangan_pribadi.db"; 
    public static Connection getConnection() throws SQLException { 
        return DriverManager.getConnection(URL); 
    } 
}
