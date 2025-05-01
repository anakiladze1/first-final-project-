package ge.tbcadacemy.steps;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import ge.tbcadacemy.pages.paginationTestPage;
import java.util.List;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static ge.tbcadacemy.data.Constants.*;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;


public class paginationTestStep {

    paginationTestPage paginationTestPage = new paginationTestPage();
    private List<String> page2HrefList;

    public paginationTestStep OpenSwoop() {
        open(SWOOPPAGE);
        return this;
    }

    public paginationTestStep clickCategories() {
        paginationTestPage.categories.click();
        paginationTestPage.chooseCategory.click();

        assertFalse(paginationTestPage.Offers.isEmpty());

        return this;
    }
    public paginationTestStep assertPagesHaveDifferentOffers(int firstPage, int secondPage) {

        paginationTestPage.pageNumebers.findBy(text(String.valueOf(firstPage))).click();
        sleep(5000);

        assertFalse(paginationTestPage.Offers.isEmpty());



        List<String> firstPageHrefs = paginationTestPage.Offers
                .stream()
                .map(offer -> offer.getAttribute(HREF))
                .toList();


        paginationTestPage.pageNumebers.findBy(text(String.valueOf(secondPage))).click();
        sleep(5000);
       assertFalse(paginationTestPage.Offers.isEmpty());


        List<String> secondPageHrefs = paginationTestPage.Offers
                .stream()
                .map(offer -> offer.getAttribute(HREF))
                .toList();

        assertNotEquals(firstPageHrefs, secondPageHrefs);

        return this;
    }



    public paginationTestStep clickNextButton() {


        while (true) {

            if (!paginationTestPage.nextButton.exists() || !paginationTestPage.nextButton.isEnabled()) {

                break;
            }

            paginationTestPage.nextButton.click();


            assertFalse(paginationTestPage.Offers.isEmpty());


            SelenideElement highlightedPage = paginationTestPage.pageNumebers
                    .findBy(Condition.cssClass(GREENHIGHLIGHT));

            highlightedPage.should(matchText("\\d+"));
        }

        return this;
    }

    public paginationTestStep clickPreviousButton() {


        while (true) {

            if (!paginationTestPage.previusButton.exists() || !paginationTestPage.previusButton.isEnabled()) {

                break;
            }

            paginationTestPage.previusButton.click();


            assertFalse(paginationTestPage.Offers.isEmpty());


            SelenideElement highlightedPage = paginationTestPage.pageNumebers
                    .findBy(Condition.cssClass(GREENHIGHLIGHT));

            highlightedPage.should(matchText("\\d+"));
        }

        return this;
    }
}
