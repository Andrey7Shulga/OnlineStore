package sel.automation.practice.tests;

import org.junit.jupiter.api.Test;
import sel.automation.practice.pages.LoginPage;
import sel.automation.practice.pages.MainPage;
import sel.automation.practice.pages.ShoppingCartPage;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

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

        $(".showcart").click();

        $("#mini-cart").shouldBe(visible);
    }

    @Test
    void shouldClearCartForDemoCustomer() {
        loginAsDemoCustomer();

        ShoppingCartPage shoppingCartPage = page(ShoppingCartPage.class);

        shoppingCartPage
                .openCart()
                .removeItemIfPresent();

        $(".cart-empty")
                .shouldBe(visible)
                .shouldHave(text("You have no items in your shopping cart."));
    }

    private void loginAsDemoCustomer() {
        MainPage.openHomePage().clickSignIn();

        LoginPage loginPage = page(LoginPage.class);

        loginPage
                .setEmail("roni_cost@example.com")
                .setPassword("roni_cost3@example.com")
                .clickSignIn();
    }
}