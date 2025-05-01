package ge.tbcadacemy.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class numberOfGuestsTestPage {
    public SelenideElement EatAndDrinkCategory=$x("//a[.//p[text()='კვება']]");
    public ElementsCollection guestsAmount= $$x("//div[contains(@id, 'headlessui-disclosure-panel')]//label[contains(@class, 'cursor-pointer')]"),
            offersTitle=$$(".text-primary_black-100-value.text-md.leading-5.font-tbcx-medium.line-clamp-2"),
            offers=$$("div.grid .relative .group");
}
