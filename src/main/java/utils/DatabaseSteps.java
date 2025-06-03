package utils;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseSteps {
    public ResultSet getAllRegistrationData() {
        try {
            Connection conn = utils.MSSQLConnection.connect();
            Statement stmt = conn.createStatement();
            return stmt.executeQuery("select * from booking_cases");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}