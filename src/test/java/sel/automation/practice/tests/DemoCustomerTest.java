package sel.automation.practice.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import sel.automation.practice.dto.ProductOptions;
import sel.automation.practice.pages.CartPage;
import sel.automation.practice.pages.MainPage;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Demo Customer Tests")
public class DemoCustomerTest extends BaseTest {

    private static final String CONFIGURABLE_PRODUCT = "Jupiter All-Weather Trainer";

    @Test
    @DisplayName("Demo customer can add a product to the cart")
    void shouldAddProductToCartForDemoCustomer() {
        loginAsDemoCustomer();

        addFusionBackpackToCart();

        $(".showcart").click();

        $("#mini-cart").shouldBe(visible);
    }

    @Test
    @DisplayName("Cart displays the correct product and quantity")
    void shouldDisplayProductAndQuantityInCartForDemoCustomer() {
        clearCartForDemoCustomer();

        addFusionBackpackToCart();

        CartPage cartPage = page(CartPage.class);

        cartPage.openFullCart();

        assertTrue(cartPage.isProductInCart(NON_CONFIGURABLE_PRODUCT));
        assertEquals("1", cartPage.getProductQuantity(NON_CONFIGURABLE_PRODUCT));
    }

    @Test
    @DisplayName("Demo customer can clear the cart")
    void shouldClearCartForDemoCustomer() {
        clearCartForDemoCustomer();

        $(".cart-empty")
                .shouldBe(visible)
                .shouldHave(text("You have no items in your shopping cart."));
    }

    @Test
    @DisplayName("Demo customer can add a configurable product with selected options")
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
}