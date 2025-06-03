package data;

import org.testng.annotations.DataProvider;
import utils.DatabaseSteps;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class dataProvider {

    @DataProvider(name = "bookingData")
    public Iterator<Object[]> getBookingData() throws Exception {
        DatabaseSteps database = new DatabaseSteps();
        ResultSet rs = database.getAllRegistrationData();
        List<Object[]> data = new ArrayList<>();

        while (rs.next()) {
            int id = rs.getInt("id");
            String destination = rs.getString("destination");
            String checkIn = rs.getString("check_in");
            String checkOut = rs.getString("check_out");
            int guests = rs.getInt("guests");

            data.add(new Object[]{destination, checkIn, checkOut, guests});
        }

        return data.iterator();
    }
}
