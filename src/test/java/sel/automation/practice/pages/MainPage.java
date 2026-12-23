package sel.automation.practice.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import sel.automation.practice.dto.ProductOptions;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThanOrEqual;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.ScrollIntoViewOptions.Block.center;
import static com.codeborne.selenide.ScrollIntoViewOptions.Block.start;
import static com.codeborne.selenide.ScrollIntoViewOptions.instant;
import static com.codeborne.selenide.Selenide.*;

public class MainPage {

    private static final String BASE_URL = "https://demo.mage-os.org/";
    private static final String CUSTOMER_MENU = ".customer-welcome";
    private static final String CUSTOMER_LOGIN = "a[href*='customer/account/login']";
    private static final String CUSTOMER_LOGOUT = "a[href*='customer/account/logout']";
    private static final String SIGN_IN_LINK = ".authorization-link a";
    private static final String SIGN_OUT_LINK = ".customer-welcome a[href*='/customer/account/logout/']";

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

    public boolean isCustomerLoggedIn(String email) {
        return $(".block-dashboard-info .box-information .box-content")
                .shouldBe(visible)
                .getText()
                .contains(email);
    }

    public void clickCustomerMenu() {
        $("[data-action='customer-menu-toggle']")
                .shouldBe(visible)
                .click();

        $(".customer-menu")
                .shouldBe(visible)
                .shouldHave(attribute("aria-hidden", "false"));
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
        return $(SIGN_OUT_LINK).isDisplayed();
    }

    public MainPage addProductToCart(String productName) {
        SelenideElement addToCartButton = $x(
                "//li[.//a[normalize-space()='" + productName + "']]" +
                        "//button[@class='action tocart primary']"
        );

        addToCartButton
                .shouldBe(visible)
                .shouldBe(enabled)
                .scrollIntoView(instant().block(center));

        SelenideElement productForm = addToCartButton.closest("form")
                .shouldBe(visible);

        productForm.submit();

        return this;
    }

    public MainPage hoverMenuItem(String menuItemName) {
        SelenideElement menuItem = $$("#store\\.menu .navigation li > a")
                .findBy(exactText(menuItemName))
                .shouldBe(visible);
        SelenideElement submenu = menuItem.parent().$(".submenu");

        menuItem.scrollIntoView(instant().block(center));

        $("#store\\.menu").shouldBe(visible);

        actions().moveToElement(menuItem).perform();

        submenu.shouldBe(visible);

        return this;
    }

    public MainPage hoverSubMenuItem(String menuItemName) {
        SelenideElement menuItem = $$("#store\\.menu .navigation .submenu a")
                .findBy(exactText(menuItemName))
                .shouldBe(visible);

        actions().moveToElement(menuItem).perform();

        menuItem.parent().$(".submenu").shouldBe(visible);

        return this;
    }

    public MainPage clickMenuItem(String menuItemName) {
        SelenideElement subMenuItem = $$("#store\\.menu .navigation .submenu a")
                .findBy(exactText(menuItemName))
                .shouldBe(visible);

        subMenuItem.click();

        return this;
    }

    public ProductOptions selectFirstProductOptions(String productName) {
        SelenideElement product = $x(
                "//div[contains(@class, 'product-item-info')]" +
                        "[.//a[normalize-space()='" + productName + "']]"
        );

        SelenideElement sizeOption = product
                .$("[data-attribute-code='size'] .swatch-option");

        sizeOption.shouldBe(visible).click();
        sizeOption.shouldHave(attribute("aria-checked", "true"));

        String size = sizeOption.getAttribute("data-option-label");

        SelenideElement colorOption = product
                .$("[data-attribute-code='color'] .swatch-option");

        colorOption.shouldBe(visible).click();
        colorOption.shouldHave(attribute("aria-checked", "true"));

        String color = colorOption.getAttribute("data-option-label");

        return new ProductOptions(size, color);
    }

    public void printCustomerWelcomeHtml() {
        System.out.println(
                "CUSTOMER WELCOME HTML:\n"
                        + $(".customer-welcome").getAttribute("outerHTML")
        );
    }

    public void printCustomerGreetingHtml() {
        System.out.println(
                "CUSTOMER GREETING HTML:\n"
                        + $(".greet.welcome").getAttribute("outerHTML")
        );
    }
}