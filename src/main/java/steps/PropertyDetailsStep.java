package steps;

import com.microsoft.playwright.Page;
import io.qameta.allure.Step;
import pages.OfferDetailsPage;
import pages.OffersPageAfterFiltering;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class PropertyDetailsStep {
    Page page;
    OffersPageAfterFiltering offersPageAfterFiltering;
    OfferDetailsPage offerDetailsPage;


    public PropertyDetailsStep(Page page) {
        this.page = page;
        this.offersPageAfterFiltering= new OffersPageAfterFiltering(page);
        this.offerDetailsPage=new OfferDetailsPage(page);
    }
    @Step("Click on an offer from the filtered results")
    public PropertyDetailsStep clickOnOffer(){
        offersPageAfterFiltering.offerCard.click();
        return this;
    }
    @Step("Validate that the property title matches between list and details page")
    public PropertyDetailsStep validateTitle(){
        assertThat(offerDetailsPage.title).hasText(offersPageAfterFiltering.title.innerText());


        return this;
    }  @Step("Validate that the property review score")
    public PropertyDetailsStep validateReview(){
        assertThat(offerDetailsPage.Review).hasText(offersPageAfterFiltering.review.innerText());
        return this;
    }
    @Step("Validate that the property address matches between list and details page")
    public PropertyDetailsStep validateAddress(){
        String Address = offersPageAfterFiltering.address.innerText();
        offerDetailsPage.address.scrollIntoViewIfNeeded();

        assertThat(offerDetailsPage.address).containsText(Address);
        return this;
    }
}
