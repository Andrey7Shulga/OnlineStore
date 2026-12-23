package sel.automation.practice.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.extension.ExtendWith;
import sel.automation.practice.listeners.TestWatcherExtension;
import sel.automation.practice.pages.LoginPage;
import sel.automation.practice.pages.MainPage;
import sel.automation.practice.pages.ShoppingCartPage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

@ExtendWith(TestWatcherExtension.class)
public class BaseTest {

    @BeforeAll
    public static void setup() {
        Configuration.timeout = 10000;
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";

        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true));
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    protected static final String NON_CONFIGURABLE_PRODUCT = "Fusion Backpack";

    protected void loginAsDemoCustomer() {
        MainPage.openHomePage().clickSignIn();

        LoginPage loginPage = page(LoginPage.class);

        loginPage
                .setEmail("roni_cost@example.com")
                .setPassword("roni_cost3@example.com")
                .clickSignIn();
    }

    protected MainPage addFusionBackpackToCart() {
        MainPage mainPage = page(MainPage.class);

        mainPage
                .hoverMenuItem("Gear")
                .clickMenuItem("Bags")
                .addProductToCart(NON_CONFIGURABLE_PRODUCT);

        $(".page.messages")
                .shouldHave(text(productIsAdded(NON_CONFIGURABLE_PRODUCT)));

        return mainPage;
    }

    protected void clearCartForDemoCustomer() {
        loginAsDemoCustomer();

        ShoppingCartPage shoppingCartPage = page(ShoppingCartPage.class);

        shoppingCartPage
                .openCart()
                .emptyCart();
    }

    protected String productIsAdded(String productName) {
        return "You added %s to your shopping cart.".formatted(productName);
    }
}