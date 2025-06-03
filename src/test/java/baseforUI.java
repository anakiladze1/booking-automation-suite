import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.*;

import steps.DesktopPageStep;
import steps.MobilePageStep;
import steps.TabletPageStep;



public class baseforUI {
    Playwright playwright;
    Browser browser;
    Page page;
    TabletPageStep tabletPageStep;
    DesktopPageStep desktopPageStep;
    MobilePageStep mobilePageStep;
    @Parameters({"browser"})
    @BeforeClass
    public void setUp(@Optional("chrome") String browserName ) {

        playwright = Playwright.create();
        BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions()
                .setHeadless(false)
                .setSlowMo(1500);


        switch (browserName.toLowerCase()) {
            case "chrome":
                browser = playwright.chromium().launch(launchOptions);
                break;
            case "webkit":
                browser = playwright.webkit().launch(launchOptions);
                break;
        }

    }
    @BeforeMethod
    public void initSteps() {

        page = browser.newPage();
        tabletPageStep = new TabletPageStep(page);
        mobilePageStep = new MobilePageStep(page);
        desktopPageStep = new DesktopPageStep(page);


    }

    @AfterClass
    public void closeBrowser() {
        browser.close();
        playwright.close();
    }
}
