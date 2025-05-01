package ge.tbcadacemy.steps;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import ge.tbcadacemy.data.Enums.NumberOfGuests;
import ge.tbcadacemy.pages.numberOfGuestsTestPage;

import static com.codeborne.selenide.Selenide.*;
import static ge.tbcadacemy.data.Constants.SWOOPPAGE;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class numberOfGuestsTestStep {
    numberOfGuestsTestPage numberOfGuestsTestPage = new numberOfGuestsTestPage();

    public numberOfGuestsTestStep openPage() {
        open(SWOOPPAGE);
        return this;
    }

    public numberOfGuestsTestStep goToEatAndDrinkCategory() {
        numberOfGuestsTestPage.EatAndDrinkCategory.click();

        return this;
    }

    public numberOfGuestsTestStep selectGuestAmount() {
        sleep(5000);

        assertFalse(numberOfGuestsTestPage.guestsAmount.isEmpty());

        numberOfGuestsTestPage.guestsAmount.findBy(Condition.text(NumberOfGuests.ELEVEN_TO_FIFTEEN.getLabel())).click();

        return this;

    }
    public numberOfGuestsTestStep validateGuestCapasity() {

        assertFalse(numberOfGuestsTestPage.offers.isEmpty());
        sleep(5000);
        assertFalse(numberOfGuestsTestPage.offersTitle.isEmpty());
        for (SelenideElement offerTitle : numberOfGuestsTestPage.offersTitle) {
            String offerText = offerTitle.getText();
            assertTrue(offerText.contains("11")||offerText.contains("12")||offerText.contains("13")
                    ||offerText.contains("14")||offerText.contains("15"));

        }

        return this;}
}

