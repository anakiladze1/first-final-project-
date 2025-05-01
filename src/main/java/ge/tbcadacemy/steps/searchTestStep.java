package ge.tbcadacemy.steps;
import ge.tbcadacemy.pages.searchTestPage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;
import static ge.tbcadacemy.data.Constants.*;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;


public class searchTestStep {

    searchTestPage searchTestPage=new searchTestPage();
    public searchTestStep Open() {
        open(SWOOPPAGE);
        return this;
    }
    public searchTestStep Search() {
        searchTestPage.searchField.click();
        searchTestPage.searchField.setValue(SEARCHWINE).pressEnter();


        return this;
    }
    public searchTestStep ContainsAtLeastOneOffer() {
        assertFalse(searchTestPage.offers.isEmpty());
        return this;
    }
    public searchTestStep searchResultIncludesKeyword() {

//        ეს აქ რომ არ დამეწერა არ ეძებდა სათაურებს. timeout-ის გაზრდაც ვცადე მაგრამ მაინც არ ქნა
        sleep(5000);

        assertFalse(searchTestPage.title.isEmpty());

        for (int i = 0; i < searchTestPage.offers.size(); i++) {

            String titleText = searchTestPage.title.get(i).getText();


            assertTrue(titleText.contains(SEARCHWINE));
        }

        return this;
    }

    public searchTestStep clearSearchInput() {
        searchTestPage.searchField.click();
        searchTestPage.searchField.clear();
        return this;
    }
    public searchTestStep enterInvalidSearch() {
        searchTestPage.searchField.setValue(INVALIDTEXT).pressEnter();
        searchTestPage.nothingFound.shouldHave(text(NOTFOUNDTEXT));
        return this;
    }

}
