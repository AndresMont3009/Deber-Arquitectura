package maDataAccess;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public abstract class maSQLiteDataHelper {
    private static String DBPathConnection = "jdbc:sqlite:maDatabase//maEXOBOT.sqlite";
    private static Connection conn = null;
    protected maSQLiteDataHelper(){}

    protected static synchronized Connection openConnection () throws Exception {
        try {
            if (conn == null ) {
                conn = DriverManager.getConnection(DBPathConnection);
            }
        } catch (SQLException e) {
            throw e;
        }
        return conn;
        
    }

    protected static void closeConnection () throws Exception {
        try {
            if (conn != null ) 
                conn.close();
            
        } catch (Exception e) {
            throw e;
        }
    }
    

}
