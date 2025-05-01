package ge.tbcadacemy.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selectors.byId;
import static com.codeborne.selenide.Selenide.*;

public class filterPersistenceTestPage {
    public SelenideElement categories= $x("//button[.//p[text()='კატეგორიები']]"),
     chooseCategory =$x("//h4[text()='დასვენება']"),

    guestCheckbox = $(byId("radio-სტუმრების რაოდენობა-0")),
    priceRange=$x("//p[text()='0₾ - 100₾']"),

     offerCard = $x("//img[@alt=\"2 ადგილიანი კოტეჯი \"]");

    public ElementsCollection offersTitle = $$("h4.text-primary_black-100-value.text-md.leading-5.font-tbcx-medium.line-clamp-2"),
     offersPrice = $$("h4.text-primary_black-100-value.text-2md.leading-5.font-tbcx-bold"),
     Offers=$$("div.grid .relative .group"),
    filters=$$("div.flex.items-center.p-2\\.5.px-3.laptop\\:px-3.laptop\\:py-2\\.5.bg-secondary_gray-40-value.w-fit.rounded-\\[42px\\].gap-0\\.5");

}
