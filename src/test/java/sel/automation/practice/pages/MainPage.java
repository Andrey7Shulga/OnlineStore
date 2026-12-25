package sel.automation.practice.pages;

import com.codeborne.selenide.SelenideElement;
import sel.automation.practice.dto.ProductOptions;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.ScrollIntoViewOptions.Block.center;
import static com.codeborne.selenide.ScrollIntoViewOptions.instant;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class MainPage {

    private static final String BASE_URL = "https://demo.mage-os.org/";
    private static final String CUSTOMER_MENU = ".customer-welcome";
    private static final String CUSTOMER_LOGIN = "a[href*='customer/account/login']";
    private static final String CUSTOMER_LOGOUT = "a[href*='customer/account/logout']";
    private static final String SIGN_IN_LINK = ".authorization-link a";
    private static final String SIGN_OUT_LINK = ".customer-welcome a[href*='/customer/account/logout/']";
    private static final String STORE_SUBMENU = "#store\\.menu .navigation .submenu a";

    public static MainPage openHomePage() {
        open(BASE_URL);
        return page(MainPage.class);
    }

    public String getPageTitle() {
        return title();
    }

    public void mainPageShouldHaveUrl() {
        webdriver().shouldHave(urlContaining("/customer/account/login"));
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
        $(SIGN_IN_LINK).shouldBe(visible);
        $(CUSTOMER_MENU).shouldNotBe(visible);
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
        SelenideElement menuItem = $$(STORE_SUBMENU)
                .findBy(exactText(menuItemName))
                .shouldBe(visible);

        actions().moveToElement(menuItem).perform();

        menuItem.parent().$(".submenu").shouldBe(visible);

        return this;
    }

    public MainPage clickMenuItem(String menuItemName) {
        SelenideElement subMenuItem = $$(STORE_SUBMENU)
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

        //Choose a size
        String size = getProductOptionName(product, "size");

        //Choose a color
        String color = getProductOptionName(product, "color");

        return new ProductOptions(size, color);
    }

    private String getProductOptionName(SelenideElement product, String productOption) {
        SelenideElement element = product
                .$("[data-attribute-code='%s'] .swatch-option".formatted(productOption));
        element.shouldBe(visible).click();
        element.shouldHave(attribute("aria-checked", "true"));

        return element.getAttribute("data-option-label");
    }
}