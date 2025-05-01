import ge.tbcadacemy.steps.*;
import org.testng.annotations.Test;

public class CoreFunctionalityTests extends base {
    searchTestStep searchTestStep=new searchTestStep();
    paginationTestStep paginationTestStep=new paginationTestStep();
    numberOfGuestsTestStep  numberOfGuestsTestStep=new numberOfGuestsTestStep();
    offerDetailsConsistencyTestStep  offerDetailsConsistencyTestStep=new offerDetailsConsistencyTestStep();
    filterPersistenceTestStep filterPersistenceTestStep=new filterPersistenceTestStep();

    @Test
    public void searchTestStep() {
        searchTestStep
                .Open()
                .Search()
                .ContainsAtLeastOneOffer()
                .searchResultIncludesKeyword()
                .clearSearchInput()
                .enterInvalidSearch();
    }
    @Test
    public void paginationTestStep() {
        paginationTestStep
                .OpenSwoop()
                .clickCategories()
                .assertPagesHaveDifferentOffers(1,2)
                .assertPagesHaveDifferentOffers(2,3)
                .clickNextButton()
                .clickPreviousButton();

    }
    @Test
    public void numberOfGuestsTestStep() {
        numberOfGuestsTestStep
                .openPage()
                .goToEatAndDrinkCategory()
                .selectGuestAmount()
                .validateGuestCapasity();

    }
    @Test
    public void offerDetailsConsistencyTestStep() {
        offerDetailsConsistencyTestStep
                .openPage()
                .goToSportsPage()
                .validateOfferDetails();

    }
    @Test
    public void filterPersistenceTestStep() {
        filterPersistenceTestStep
                .OpenSwoopPage()
                .clickCategories()
                .applyFilters()
                .validateFilters()
                .openOffersDetailsPage()
                .goBack()
                .validateFiltersAreApplied();
    }
}
