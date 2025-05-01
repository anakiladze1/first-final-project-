package ge.tbcadacemy.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class UIResponsivenessTestsPage {
    public SelenideElement searchField = $x("//input[@placeholder=\"მოძებნე კომპანია ან შეთავაზება\"]"),
    searchBar = $x("//img[@src=\"/icons/search-light.svg\"]"),
    Menu = $("img[alt=\"search\"][src=\"/icons/search-light.svg\"]"),
     header = $("div.sticky"),

    filter=$$("div.flex.flex-col.gap-6.whitespace-nowrap.w-full").get(1),
    filterButton=$("p[type=\"subtitle\"]"),
    grid=$(".laptop\\:grid-cols-3"),
    categories= $("a:has(img[src*='dasveneba.png'])");

    public ElementsCollection footer=$$(".cursor-pointer.flex.items-center.h-7.laptop\\:h-0.hover\\:underline.underline-offset-6\n");

}
