package steps;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;
import pages.DataDrivenPage;

public class DataDrivenStep {
    Page page;
    DataDrivenPage dataDrivenPage;

    public DataDrivenStep(Page page) {
        this.page = page;
        this.dataDrivenPage = new DataDrivenPage(page);
    }

    @Step("Input place: {destination}")
    public DataDrivenStep inputPlace(String destination) {
        dataDrivenPage.Place.fill(destination);
        return this;
    }
    @Step("Select dates: Check-in: {checkIn}, Check-out: {checkOut}")
    public DataDrivenStep selectDates(String checkIn, String checkOut) {
        dataDrivenPage.Date.click();
        dataDrivenPage.getCheckInDate(checkIn).click();
        dataDrivenPage.getCheckoutDate(checkOut).click();


        return this;
    }


    @Step("Select guests amount: {guests}")
    public DataDrivenStep selectGuestsAmount(int guests) {
        dataDrivenPage.Guest.click();


        String valueStr = dataDrivenPage.GuestAmount.innerText();


        int current = Integer.parseInt(valueStr.trim());


        while (current > 1) {
            dataDrivenPage.GuestAmountDecrease.click();
            current--;
        }


        for (int i = 1; i < guests; i++) {
            dataDrivenPage.GuestAmountIncrease.click();
        }

        return this;
    }

    @Step("Click search button")
    public DataDrivenStep clickSearch() {
        dataDrivenPage.SearchBar.click();
        return this;
    }
}
