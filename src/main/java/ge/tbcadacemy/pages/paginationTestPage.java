package ge.tbcadacemy.pages;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;


public class paginationTestPage {
    public SelenideElement categories= $x("//button[.//p[text()='კატეგორიები']]"),
     chooseCategory=$x("//a[.//h4[text()='გართობა']]"),
     nextButton=$x("//div[contains(@class, 'cursor-pointer')]/img[@alt='right arrow']"),
     previusButton=$x("//div[contains(@class, 'cursor-pointer')]//img[@alt='left arrow']");


    public ElementsCollection Offers=$$("div.grid .relative .group"),
    pageNumebers=$$("div.w-9.h-9.cursor-pointer.text-md");



}
