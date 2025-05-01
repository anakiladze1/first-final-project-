package ge.tbcadacemy.steps;


import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import ge.tbcadacemy.data.models.offer;
import ge.tbcadacemy.pages.filterPersistenceTestPage;

import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

import static ge.tbcadacemy.data.Constants.*;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class filterPersistenceTestStep {

    filterPersistenceTestPage filterPersistenceTestPage = new filterPersistenceTestPage();

    public filterPersistenceTestStep OpenSwoopPage() {
        open(SWOOPPAGE);
        return this;
    }

    public filterPersistenceTestStep clickCategories() {
        filterPersistenceTestPage.categories.click();
        filterPersistenceTestPage.chooseCategory.click();

        assertFalse(filterPersistenceTestPage.Offers.isEmpty());

        return this;
    }

    public filterPersistenceTestStep applyFilters() {
        filterPersistenceTestPage.priceRange.click();
        filterPersistenceTestPage.guestCheckbox.click();

        assertFalse(filterPersistenceTestPage.Offers.isEmpty());

        return this;

    }

    public filterPersistenceTestStep validateFilters() {
        sleep(5000);
        validateOffers(filterPersistenceTestPage.offersTitle, filterPersistenceTestPage.offersPrice);
        return this;
        
    }

    public filterPersistenceTestStep openOffersDetailsPage() {

        filterPersistenceTestPage.offerCard.click();
        sleep(3000);

        return this;

    }

    public filterPersistenceTestStep goBack() {
        Selenide.back();

        return this;
    }

    public filterPersistenceTestStep validateFiltersAreApplied() {
        sleep(3000);
//        assertTrue(filterPersistenceTestPage.guestCheckbox.isSelected());
        filterPersistenceTestPage.filters.get(0).shouldHave(text(PRICE));
        filterPersistenceTestPage.filters.get(1).shouldHave(text(GUESTS));


        validateOffers(filterPersistenceTestPage.offersTitle, filterPersistenceTestPage.offersPrice);
        return this;
    }

        private void validateOffers (ElementsCollection titles, ElementsCollection prices){
            assertFalse(prices.isEmpty());
            assertFalse(titles.isEmpty());

            List<offer> offers = new ArrayList<>();
            for (SelenideElement offerTitle : titles) {
                String title = offerTitle.getText();
                for (SelenideElement price : prices) {
                    String offerPrice = price.getText();
                    offers.add(new offer(title, offerPrice));
                }
            }

            for (offer offer : offers) {
                assertTrue(offer.getTitle().contains("2"));
            }

            for (offer offer : offers) {
                boolean isValidPrice = offer.getPrice().matches(".*\\b(100|[1-9]?[0-9])\\b.*");
                assertTrue(isValidPrice);
            }
        }
    }

