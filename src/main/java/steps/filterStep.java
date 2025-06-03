package steps;
import Enums.ReservationPolicy;
import Enums.ReviewScore;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;
import model.offers;
import pages.OffersPage;
import java.util.ArrayList;
import java.util.List;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static data.Constants.*;


public class filterStep {
    Page page;
    OffersPage offersPage;

    public filterStep(Page page) {
        this.page = page;
        this.offersPage = new OffersPage(page);
    }
    @Step("Validate that all hotel offers are visible")
    public filterStep validateHotels(){
        int count = offersPage.offerCards.count();
        for (int i = 0; i < count; i++) {
            assertThat(offersPage.offerCards.nth(i)).isVisible();
        }
        return this;
    }
    @Step("Apply filters: Free Cancellation and No Prepayment")
    public filterStep FilterByReservationPolicy(){
        String label = ReservationPolicy.FREE_CANCELLATION.getLabel();
        String label2 = ReservationPolicy.NO_PREPAYMENT.getLabel();


        for (int i = 0; i < offersPage.Filters.count(); i++) {
            String filterText = offersPage.Filters.nth(i).innerText().trim();
            if (filterText.contains(label)) {
                offersPage.Filters.nth(i).scrollIntoViewIfNeeded();
                offersPage.Filters.nth(i).click(new Locator.ClickOptions().setForce(true));
                break;
            }
        }
        for (int i = 0; i < offersPage.Filters.count(); i++) {
            String filterText = offersPage.Filters.nth(i).innerText().trim();
            if (filterText.contains(label2)) {
                offersPage.Filters.nth(i).scrollIntoViewIfNeeded();
                offersPage.Filters.nth(i).click(new Locator.ClickOptions().setForce(true));
                break;
            }
        }
        return this;
    }
    @Step("Apply filter by review score: Wonderful")
    public filterStep FilterByReviewScore(){


        String label = ReviewScore.WONDERFUL.getLabel();

        for (int i = 0; i < offersPage.Filters.count(); i++) {
            String filterText = offersPage.Filters.nth(i).innerText().trim();
            if (filterText.contains(label)) {
                offersPage.Filters.nth(i).scrollIntoViewIfNeeded();
                offersPage.Filters.nth(i).click(new Locator.ClickOptions().setForce(true));
                break;
            }
        }
        return this;

    }
    @Step("Validate that all offers match the reservation policy filter")
    public filterStep validateReservationPolicyFilter() {

        int count = offersPage.offerCards.count();

        for (int i = 0; i < count; i++) {
            String reservationText = offersPage.ReservationPolicy.nth(i).innerText().trim();


            offers offer = new offers(reservationText, null);

            String policy = offer.getReservationPolicy();
            offersPage.ReservationPolicy.first().waitFor(new Locator.WaitForOptions().setTimeout(5000));

            if (!policy.contains(FREECANCELATION) && !policy.contains(NOPAYMENTNEDDED)) {
                throw new AssertionError(RESERVATIONPOLICYERROR + policy);
            }

        }
        return this;
    }
    @Step("Validate that all offers have review score >= 8")
        public filterStep validateReviewScoreFilter() {
            int count = offersPage.offerCards.count();

            for (int i = 0; i < count; i++) {
                String reviewScoreText = offersPage.ReviewScore.nth(i).innerText().trim();


                offers offer = new offers(null, reviewScoreText);


                double reviewScore = Double.parseDouble(offer.getReviewScore());
                if (reviewScore < 8.0) {
                    throw new AssertionError(REVIEWFILTERERROR+ reviewScore);
                }
            }
            return this;
        }
    @Step("Sort offers by price (lowest to highest)")
        public filterStep sortByPrice() {
            offersPage.SortBy.click();
            offersPage.SortByPrice.click();
            return this;

        }
    @Step("Validate offers are sorted by price")
    public filterStep validateSortedByPrice() {
        List<Double> pricesList = new ArrayList<>();

        for (int i = 0; i < offersPage.Prices.count(); i++) {
            String priceText = offersPage.Prices.nth(i).innerText().trim();
            priceText = priceText.replaceAll("[^0-9.]", "");

            if (!priceText.isEmpty()) {
                double price = Double.parseDouble(priceText);
                pricesList.add(price);
            }
        }

        for (int i = 0; i < pricesList.size() - 1; i++) {
            if (pricesList.get(i) > pricesList.get(i + 1)) {
                throw new AssertionError(SORTEPPRICEERROR);
            }
        }

        return this;
    }


}
