package steps;
import com.microsoft.playwright.ElementHandle;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import io.qameta.allure.Step;
import pages.MobilePage;
import static data.Constants.PAGE;

public class MobilePageStep {
    Page page;
    MobilePage mobilePage;
    public MobilePageStep(Page page) {
        this.page = page;
        this.mobilePage = new MobilePage(page);

    }
    @Step("Set mobile viewport and navigate to page")
    public MobilePageStep setViewportAndNavigate() {
        page.setViewportSize(375, 667);
        page.navigate(PAGE);
        return this;
    }
    @Step("Verify hamburger menu is visible on mobile")
    public MobilePageStep visibleHumurgerManu(){
        PlaywrightAssertions.assertThat(mobilePage.HamburgerManu).isVisible();
        return this;
    }
    @Step("footers are stacked")
    public MobilePageStep validateStackedFooters(){
        ElementHandle firstFooter = mobilePage.footers.nth(0).elementHandle();
        double expectedX = firstFooter.boundingBox().x;

        int count = mobilePage.footers.count();
        for (int i = 0; i < count; i++) {
            ElementHandle footer = mobilePage.footers.nth(i).elementHandle();
            double actualX = footer.boundingBox().x;

            if (actualX != expectedX) {
                throw new AssertionError(expectedX +  actualX);
            }
        }
        return  this;
    }
}
