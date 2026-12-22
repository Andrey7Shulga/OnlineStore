package sel.automation.practice.tests;

import org.junit.jupiter.api.Test;
import sel.automation.practice.pages.LoginPage;
import sel.automation.practice.pages.MainPage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.page;

public class DemoCustomerTest extends BaseTest {

    @Test
    void shouldAddProductToCartForDemoCustomer() {
        loginAsDemoCustomer();

        MainPage mainPage = page(MainPage.class);

        mainPage
                .hoverMenuItem("Gear")
                .clickMenuItem("Bags")
                .addProductToCart("Fusion Backpack");

        $(".page.messages").shouldHave(
                text("You added Fusion Backpack to your shopping cart.")
        );
    }

    private void loginAsDemoCustomer() {
        MainPage.openHomePage().clickSignIn();

        page(LoginPage.class)
                .setEmail("roni_cost@example.com")
                .setPassword("roni_cost3@example.com")
                .clickSignIn();
    }
}