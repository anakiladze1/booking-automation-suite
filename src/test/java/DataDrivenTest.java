import io.qameta.allure.Description;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners({AllureTestNg.class})
public class DataDrivenTest extends Base {
    @Test(dataProvider = "bookingData", dataProviderClass = data.dataProvider.class)
    @Description("Fills booking form using data provider input ")
    public void fillBooking(String destination, String checkIn, String checkOut, int guests) {
        dataDrivenStep
                .inputPlace(destination)
                .selectDates(checkIn, checkOut)
                .selectGuestsAmount(guests)
                .clickSearch();

    }
}
