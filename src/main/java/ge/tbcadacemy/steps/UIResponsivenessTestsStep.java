package ge.tbcadacemy.steps;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.SelenideElement;
import ge.tbcadacemy.pages.UIResponsivenessTestsPage;

import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static ge.tbcadacemy.data.Constants.*;


public class UIResponsivenessTestsStep {
    UIResponsivenessTestsPage UIResponsivenessTestsPage = new UIResponsivenessTestsPage();


public UIResponsivenessTestsStep openPageWithSize(String browserSize) {
    Configuration.browserSize = browserSize;
    open(SWOOPPAGE);
    return this;
}
    public UIResponsivenessTestsStep Searchbar(){
        UIResponsivenessTestsPage.searchField.shouldBe(visible);
        return this;
    }
    public UIResponsivenessTestsStep NoHumburgerIcon() {
        UIResponsivenessTestsPage.Menu.shouldNotBe(visible);
        return this;
    }
    public UIResponsivenessTestsStep footersHoryzontally() {


        int expectedY = UIResponsivenessTestsPage.footer.first().getLocation().getY();

        for (SelenideElement link :UIResponsivenessTestsPage.footer) {
            int actualY = link.getLocation().getY();
           
//            if (expectedY != actualY) {
//                throw new AssertionError(FOOTERHORIZONTALLY);
//            }
            assertEquals(actualY, expectedY, FOOTERHORIZONTALLY);
        }
    return this;
    }

    public UIResponsivenessTestsStep searchBarIconIsVisible() {
    UIResponsivenessTestsPage.searchField.shouldNotBe(visible);
        UIResponsivenessTestsPage.searchBar.shouldBe(visible);
    return this;}
    public UIResponsivenessTestsStep HumburgerIcon() {
        UIResponsivenessTestsPage.Menu.shouldBe(visible);
        return this;

    }
    public UIResponsivenessTestsStep FooterStackVertically() {

            int expectedX = UIResponsivenessTestsPage.footer.first().getLocation().getX();

            for (SelenideElement link :UIResponsivenessTestsPage.footer) {
                int actualX = link.getLocation().getX();
                if (expectedX != actualX) {
                    throw new AssertionError(FOOTERVERTICALLY);
                }
                        assertEquals(actualX, expectedX, FOOTERHORIZONTALLY);
            }
            return this;

    }
    public UIResponsivenessTestsStep validateFilterSection() {

    UIResponsivenessTestsPage.filter.shouldNotBe(visible);
    UIResponsivenessTestsPage.filterButton.shouldBe(visible).click();
    UIResponsivenessTestsPage.filter.shouldBe(visible);


    return this;
    }
    public UIResponsivenessTestsStep headerShouldBeSticky() {

        UIResponsivenessTestsPage.header.shouldBe(visible);

        UIResponsivenessTestsPage.header.shouldHave(cssClass("sticky"));
        return this;
    }
    public  UIResponsivenessTestsStep clickCategories() {
        UIResponsivenessTestsPage.categories.shouldBe(visible).click();

        return this;
    }

    public UIResponsivenessTestsStep twoOfferINARow() {
    assertTrue(UIResponsivenessTestsPage.grid.getAttribute("class").contains("grid-cols-2"));


        return this;
    }
    public UIResponsivenessTestsStep oneOfferINARow() {
    sleep(5000);
        assertTrue (UIResponsivenessTestsPage.grid.getAttribute("class").contains("grid-cols-1"));


        return this;
    }

    public UIResponsivenessTestsStep threeOfferINARow() {
            assertTrue  (UIResponsivenessTestsPage.grid.getAttribute("class").contains("grid-cols-3"));


    return this;
    }


}
