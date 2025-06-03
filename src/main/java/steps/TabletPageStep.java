package steps;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import io.qameta.allure.Step;
import pages.HomePage;
import pages.TabletPage;

import static data.Constants.PAGE;

public class TabletPageStep {
     Page page;
     TabletPage tabletPage;

    public TabletPageStep(Page page) {
        this.page = page;
        this.tabletPage = new TabletPage(page);
    }
    @Step("Set Tablet viewport and navigate to page")
    public TabletPageStep setViewportAndNavigate() {
        page.setViewportSize(768, 1023);
        page.navigate(PAGE);
        return this;
    }
    @Step("Verify hamburger menu is visible on Tablet")
    public TabletPageStep visibleSearchBar(){
        PlaywrightAssertions.assertThat(tabletPage.SearchBar).isVisible();
        return this;
    }


}
