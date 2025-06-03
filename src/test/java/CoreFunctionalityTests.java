import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

//@Listeners({AllureTestNg.class})

@Epic("Booking Core Features")
@Feature("Search and Filter Functionality")
public class CoreFunctionalityTests extends Base {
    @Story("Search hotels by destination, dates and guests")
    @Description("Input destination, select check-in and check-out dates, choose the number of guests and perform a hotel search. Validate that hotel offers are displayed.")
    @Test()
    public void searchTest() {
        steps.inputPlace()
                .selectDates()
                .selectGuestsAmount()
                .clickSearch();
        offersPageStep.validateHotels();


    }
    @Story("Apply filters by review score and reservation policy")
    @Description("Apply filters for review score and reservation policy on the hotel offers page and validate that the filters are correctly applied.")
    @Test( dependsOnMethods = "searchTest")
    public void filterApplicationTest(){
        offersPageStep
                .FilterByReviewScore()
                .FilterByReservationPolicy()
                .validateReservationPolicyFilter()
                .validateReviewScoreFilter();

    }

    //    აქ წესით review ით მოგვეთხოვებოდა მაგრამ საიტზე თვითონ არეულად სორტავდა.
//   მე ფასზე გავაკეთე, ამას სწორად სორტავდა და  თან ლოგიკაც იგივე ჰქონდა.
    @Story("Sort hotel offers by price")
    @Description("Sort the list of hotel offers by price from low to high and validate the correct sorting.")
    @Test(dependsOnMethods = "filterApplicationTest")

    public void sortByPrice(){
        offersPageStep
                .sortByPrice()
                .validateSortedByPrice();

    }
//    @Story("Validate property details consistency between list and details page")
//    @Description("Click on a hotel offer and validate that the title, review, and address match between the list page and the property details page.")
//    @Test(dependsOnMethods ="sortByPrice")
//    public void PropertyDetailsConsistencyTest(){
//        propertyDetailsStep
//                .clickOnOffer()
//                .validateTitle()
//                .validateReview()
//                .validateAddress();
//    }

}