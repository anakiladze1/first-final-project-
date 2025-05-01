package ge.tbcadacemy.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class offerDetailsConsistencyTestPage {

    public SelenideElement sportPage=$x("//a[.//p[text()='სპორტი ']]"),
    cartingPage =$("a[href=\"/offers/315603/kartingit-rbola/sporti-/kartingi/\"]"),
    title=$x("//h2[text()='კარტინგით რბოლა']"),
    price=$x("//p[contains(text(),'25.00')]"),
    description=$x("//p[text()='ასტრა პარკი | Astra Park']"),
    listingTitle=$x("//h4[text()='კარტინგით რბოლა']"),
    listingPrice=$x("//h4[contains(text(),'25.00')]"),
    listingDiscription=$x("//div[contains(text(), 'ასტრა პარკი')]");


}
