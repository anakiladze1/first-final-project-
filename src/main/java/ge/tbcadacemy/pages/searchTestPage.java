package ge.tbcadacemy.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class searchTestPage {
    public SelenideElement searchField = $x("//input[@placeholder=\"მოძებნე კომპანია ან შეთავაზება\"]"),
            nothingFound = $x("//h2");
    public ElementsCollection offers=$$("div.grid .relative .group"),
    title=$$x("//h4[@class='text-primary_black-100-value text-md leading-5 font-tbcx-medium line-clamp-2']");



}
