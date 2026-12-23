package sel.automation.practice.tests;

import com.codeborne.selenide.WebDriverRunner;
import org.junit.jupiter.api.Test;
import sel.automation.practice.dto.ProductOptions;
import sel.automation.practice.pages.CartPage;
import sel.automation.practice.pages.LoginPage;
import sel.automation.practice.pages.MainPage;
import sel.automation.practice.pages.ShoppingCartPage;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.*;

public class DemoCustomerTest extends BaseTest {

    @Test
    void shouldAddProductToCartForDemoCustomer() {
        loginAsDemoCustomer();

        addFusionBackpackToCart();

        $(".showcart").click();

        $("#mini-cart").shouldBe(visible);
    }

    @Test
    void shouldDisplayProductAndQuantityInCartForDemoCustomer() {
        clearCartForDemoCustomer();

        addFusionBackpackToCart();

        CartPage cartPage = page(CartPage.class);

        cartPage.openFullCart();

        assertTrue(cartPage.isProductInCart("Fusion Backpack"));
        assertEquals("1", cartPage.getProductQuantity("Fusion Backpack"));
    }

    @Test
    void shouldClearCartForDemoCustomer() {
        clearCartForDemoCustomer();

        $(".cart-empty")
                .shouldBe(visible)
                .shouldHave(text("You have no items in your shopping cart."));
    }

    @Test
    void shouldAddConfigurableProductToCartForDemoCustomer() {
        clearCartForDemoCustomer();

        MainPage mainPage = page(MainPage.class);

        mainPage
                .hoverMenuItem("Men")
                .hoverSubMenuItem("Tops")
                .clickMenuItem("Jackets");

        ProductOptions expectedOptions =
                mainPage.selectFirstProductOptions("Jupiter All-Weather Trainer");

        mainPage.addProductToCart("Jupiter All-Weather Trainer");

        $(".page.messages")
                .shouldHave(text("You added Jupiter All-Weather Trainer to your shopping cart."));

        CartPage cartPage = page(CartPage.class).openFullCart();

        assertAll(
                () -> assertTrue(cartPage.isProductInCart("Jupiter All-Weather Trainer")),
                () -> assertEquals(expectedOptions.size(),
                        cartPage.getProductOption("Jupiter All-Weather Trainer", "Size")),
                () -> assertEquals(expectedOptions.color(),
                        cartPage.getProductOption("Jupiter All-Weather Trainer", "Color")),
                () -> assertEquals("1",
                        cartPage.getProductQuantity("Jupiter All-Weather Trainer"))
        );
    }

    private void loginAsDemoCustomer() {
        MainPage.openHomePage().clickSignIn();

        LoginPage loginPage = page(LoginPage.class);

        loginPage
                .setEmail("roni_cost@example.com")
                .setPassword("roni_cost3@example.com")
                .clickSignIn();
    }

    private MainPage addFusionBackpackToCart() {
        MainPage mainPage = page(MainPage.class);

        mainPage
                .hoverMenuItem("Gear")
                .clickMenuItem("Bags")
                .addProductToCart("Fusion Backpack");

        $(".page.messages")
                .shouldHave(text("You added Fusion Backpack to your shopping cart."));

        return mainPage;
    }

    private void clearCartForDemoCustomer() {
        loginAsDemoCustomer();

        ShoppingCartPage shoppingCartPage = page(ShoppingCartPage.class);

        shoppingCartPage
                .openCart()
                .emptyCart();
    }
}