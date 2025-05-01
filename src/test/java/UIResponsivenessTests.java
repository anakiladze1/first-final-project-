import ge.tbcadacemy.pages.UIResponsivenessTestsPage;
import ge.tbcadacemy.steps.UIResponsivenessTestsStep;
import org.testng.annotations.Test;

public class UIResponsivenessTests {
    UIResponsivenessTestsStep UIResponsivenessTestsStep=new UIResponsivenessTestsStep();
    @Test
    public void Desktop() {
        UIResponsivenessTestsStep
                .openPageWithSize("1920x1080")
                .Searchbar()
                .NoHumburgerIcon()
                .clickCategories()
                .threeOfferINARow()
                .footersHoryzontally();


    }
    @Test
    public void Tablet() {
        UIResponsivenessTestsStep
                .openPageWithSize("768x1024")
                .searchBarIconIsVisible()
                .HumburgerIcon()
                .clickCategories()
                .twoOfferINARow()
                .FooterStackVertically()
                .headerShouldBeSticky();
    }
    @Test
    public void Mobile() {
        UIResponsivenessTestsStep
                .openPageWithSize("375x667")
                .searchBarIconIsVisible()
                .HumburgerIcon()
                .FooterStackVertically()
                .clickCategories()
                .oneOfferINARow()
                .validateFilterSection()
                .headerShouldBeSticky();
    }

}
