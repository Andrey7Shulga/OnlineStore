package sel.automation.practice.tests;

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

    private static final String CONFIGURABLE_PRODUCT = "Jupiter All-Weather Trainer";
    private static final String NON_CONFIGURABLE_PRODUCT = "Fusion Backpack";
    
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

        assertTrue(cartPage.isProductInCart(NON_CONFIGURABLE_PRODUCT));
        assertEquals("1", cartPage.getProductQuantity(NON_CONFIGURABLE_PRODUCT));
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
                mainPage.selectFirstProductOptions(CONFIGURABLE_PRODUCT);

        mainPage.addProductToCart(CONFIGURABLE_PRODUCT);

        $(".page.messages")
                .shouldHave(text(productIsAdded(CONFIGURABLE_PRODUCT)));

        CartPage cartPage = page(CartPage.class).openFullCart();

        assertAll(
                () -> assertTrue(cartPage.isProductInCart(CONFIGURABLE_PRODUCT)),
                () -> assertEquals(expectedOptions.size(),
                        cartPage.getProductOption(CONFIGURABLE_PRODUCT, "Size")),
                () -> assertEquals(expectedOptions.color(),
                        cartPage.getProductOption(CONFIGURABLE_PRODUCT, "Color")),
                () -> assertEquals("1",
                        cartPage.getProductQuantity(CONFIGURABLE_PRODUCT))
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
                .addProductToCart(NON_CONFIGURABLE_PRODUCT);

        $(".page.messages")
                .shouldHave(text(productIsAdded(NON_CONFIGURABLE_PRODUCT)));

        return mainPage;
    }

    private void clearCartForDemoCustomer() {
        loginAsDemoCustomer();

        ShoppingCartPage shoppingCartPage = page(ShoppingCartPage.class);

        shoppingCartPage
                .openCart()
                .emptyCart();
    }

    private String productIsAdded(String productName) {
        return "You added %s to your shopping cart.".formatted(productName);
    }
}