package ge.tbcadacemy.steps;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import ge.tbcadacemy.pages.offerDetailsConsistencyTestPage;

import java.util.HashMap;
import java.util.Map;

import static com.codeborne.selenide.Selenide.*;
import static ge.tbcadacemy.data.Constants.SWOOPPAGE;

public class offerDetailsConsistencyTestStep {
    offerDetailsConsistencyTestPage offerDetailsConsistencyTestPage = new offerDetailsConsistencyTestPage();

    public offerDetailsConsistencyTestStep openPage() {
        open(SWOOPPAGE);
        return this;
    }

    public offerDetailsConsistencyTestStep goToSportsPage() {
        offerDetailsConsistencyTestPage.sportPage.click();
        return this;
    }

    public offerDetailsConsistencyTestStep validateOfferDetails() {
        Map<String, String> listingOfferData = new HashMap<>();
        listingOfferData.put("title", offerDetailsConsistencyTestPage.listingTitle.shouldBe(Condition.visible).getText());
        listingOfferData.put("price",offerDetailsConsistencyTestPage.listingPrice.shouldBe(Condition.visible).getText());
        listingOfferData.put("description", offerDetailsConsistencyTestPage.listingDiscription.shouldBe(Condition.visible).getText());



        offerDetailsConsistencyTestPage.cartingPage.click();
        Map<String, String> detailsPageData = new HashMap<>();


        detailsPageData.put("title", offerDetailsConsistencyTestPage.title.shouldBe(Condition.visible).getText());
        detailsPageData.put("price", offerDetailsConsistencyTestPage.price.shouldBe(Condition.visible).getText());
        detailsPageData.put("description", offerDetailsConsistencyTestPage.description.shouldBe(Condition.visible).getText());



        for (String key : listingOfferData.keySet()) {
            String listingValue = listingOfferData.get(key);
            String detailsValue = detailsPageData.get(key);
//            აქ ერთი პატარა სპეისის გამო მიფეილებდა და ეს ჩავამატე
            if (key.equals("price")) {
                detailsValue = detailsValue.trim().replaceAll(" ", "");
            }

            if (!listingValue.equals(detailsValue)) {
                throw new AssertionError(String.format("Mismatch in field '%s': listing='%s' but details='%s'", key, listingValue, detailsValue));
            }

        }
    return this; }
}
