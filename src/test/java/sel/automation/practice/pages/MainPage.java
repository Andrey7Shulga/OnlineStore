package sel.automation.practice.pages;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class MainPage {

    private static final String BASE_URL = "https://demo.mage-os.org/";
    private static final String CUSTOMER_MENU = ".customer-welcome";
    private static final String CUSTOMER_LOGIN = "a[href*='customer/account/login']";
    private static final String CUSTOMER_LOGOUT = "a[href*='customer/account/logout']";
    private static final String SIGN_IN_LINK = ".authorization-link a";
    private static final String SIGN_OUT_LINK_XPATH =
            "//div[@class='customer-menu' and @aria-hidden='false']//a[normalize-space()='Sign Out']";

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
        $(CUSTOMER_LOGIN).click();
    }

    public String getLoggedInCustomerName() {
        return $(".logged-in")
                .shouldHave(text("Welcome"))
                .getText();
    }

    public void clickCustomerMenu() {
        $(CUSTOMER_MENU).click();
    }

    public boolean isCustomerMenuDisplayed() {
        return $(CUSTOMER_MENU).isDisplayed();
    }

    public void clickSignOut() {
        $(CUSTOMER_LOGOUT).click();
    }

    public boolean isSignInLinkDisplayed() {
        return $(SIGN_IN_LINK).isDisplayed();
    }

    public boolean isSignOutLinkDisplayed() {
        return $x(SIGN_OUT_LINK_XPATH).isDisplayed();
    }
}