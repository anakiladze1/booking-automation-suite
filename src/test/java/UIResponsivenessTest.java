import io.qameta.allure.*;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({AllureTestNg.class})
@Epic("UI Responsiveness Testing")
@Feature("Viewport Adaptability Across Devices")
public class UIResponsivenessTest extends baseforUI{

    @Test(description = "Check Desktop View Responsiveness")
    @Story("Desktop Layout")
    public void  DesktopTest(){
        desktopPageStep.setViewportAndNavigate()
                .NotVisibleHumurgerManu();
    }


    @Test(description = "Check Tablet View Responsiveness")
    @Story("Tablet Layout")
    @Severity(SeverityLevel.NORMAL)
    public void  TabletTest(){
        tabletPageStep.setViewportAndNavigate()
                .visibleSearchBar();
    }
    @Test(description = "Check Mobile View Responsiveness")
    @Story("Mobile Layout")
    @Severity(SeverityLevel.BLOCKER)
    public void  MobileTest(){
        mobilePageStep.setViewportAndNavigate()
                .visibleHumurgerManu()
                .validateStackedFooters();
    }
//    mobileze sticky header ar chndeba

}
