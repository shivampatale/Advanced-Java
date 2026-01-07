import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static void main(String[] args) throws SQLException {
        String mysqlDriver = "com.mysql.cj.jdbc.Driver";
        String mysqlUrl = "jdbc:mysql://localhost:3306/testdb?allowPublicKeyRetrieval=true&useSSL=false";
        String username = "root";
        String password = "Shivam@123";
        Connection con = null;
        try {
            Class.forName(mysqlDriver);
            con = DriverManager.getConnection(mysqlUrl, username, password);
            System.out.println("CONNECTION SUCCESSFUL....");
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        assert con != null;
        con.close();
    }
}
