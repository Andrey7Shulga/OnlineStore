package sel.automation.practice.pages;

import static com.codeborne.selenide.Selenide.*;

public class MainPage {

    private static final String BASE_URL =
            "https://demo.mage-os.org/";

    public static MainPage openHomePage() {
        open(BASE_URL);
        return page(MainPage.class);
    }

    public String getPageTitle() {
        return title();
    }

    public boolean isLogoDisplayed() {
        return $(".logo").isDisplayed();
    }

    public void clickSignIn() {
        $("a[href*='customer/account/login']").click();
    }
}