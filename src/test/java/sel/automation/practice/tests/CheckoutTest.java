package sel.automation.practice.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import sel.automation.practice.dto.ExpectedCheckoutData;
import sel.automation.practice.pages.CartPage;
import sel.automation.practice.pages.ShoppingCartPage;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.assertAll;

@DisplayName("Checkout Tests")
public class CheckoutTest extends BaseTest {

    private static final String NEXT_BUTTON = "#shipping-method-buttons-container button[data-role='opc-continue']";

    @Test
    @DisplayName("Demo customer can proceed to checkout")
    void shouldProceedToCheckoutForDemoCustomer() {
        clearCartForDemoCustomer();

        addFusionBackpackToCart();

        CartPage cartPage = page(CartPage.class);
        cartPage.openFullCart();

        String expectedQuantity =
                cartPage.getProductQuantity(NON_CONFIGURABLE_PRODUCT);

        String expectedPrice =
                cartPage.getProductPrice(NON_CONFIGURABLE_PRODUCT);

        ShoppingCartPage shoppingCartPage = page(ShoppingCartPage.class);
        shoppingCartPage.proceedToCheckout();

        // Expand Order Summary to make product details visible for assertions.
        shoppingCartPage.expandOrderSummaryItems();

        assertAll(
                // Shipping Address
                shoppingCartPage::shippingAddressShouldBeVisible,
                () -> shoppingCartPage.newAddressShouldHaveText("New Address"),

                // Order Summary
                () -> shoppingCartPage.summaryShouldHaveProductName(NON_CONFIGURABLE_PRODUCT),
                () -> shoppingCartPage.summaryShouldHaveProductValue(expectedQuantity),
                () -> shoppingCartPage.summaryShouldHaveProductPrice(expectedPrice),

                // Shipping Methods
                () -> shoppingCartPage.shippingMethodShouldHaveSize(2),

                () -> shoppingCartPage.nextButtonShouldHaveText("Next")
        );
    }

    @Test
    @DisplayName("Demo customer can select fixed rate shipping")
    void shouldSelectFixedShippingMethodForDemoCustomer() {
        clearCartForDemoCustomer();

        addFusionBackpackToCart();

        CartPage cartPage = page(CartPage.class);
        cartPage.openFullCart();

        String expectedQuantity =
                cartPage.getProductQuantity(NON_CONFIGURABLE_PRODUCT);

        String expectedPrice =
                cartPage.getProductPrice(NON_CONFIGURABLE_PRODUCT);

        ShoppingCartPage shoppingCartPage = page(ShoppingCartPage.class);
        shoppingCartPage.proceedToCheckout();

        shoppingCartPage.flatRateClick();

        // Expected shipping data
        ExpectedCheckoutData data = shoppingCartPage.getExpectedCheckoutData();

        shoppingCartPage.nextButton().click();

        // Expand the "Items in Cart" section to display product details.
        shoppingCartPage.expandItemsInCartSection();

        assertAll(
                // Billing address
                () -> shoppingCartPage.billingAddressShouldHaveText("My billing and shipping address are the same"),
                shoppingCartPage::billingAddressShouldBeSelected,

                // Place Order Button
                () -> shoppingCartPage.buttonActionShouldHaveText("Place Order"),

                // Cart Subtotal
                () -> shoppingCartPage.summaryShouldHaveExpectedPrice(expectedPrice),

                // Shipping
                () -> shoppingCartPage.summaryShouldHaveShippingPrice(data.shippingPrice()),

                // Item in Cart
                () -> shoppingCartPage.summaryShouldHaveProductName(NON_CONFIGURABLE_PRODUCT),
                () -> shoppingCartPage.summaryShouldHaveProductValue(expectedQuantity),
                () -> shoppingCartPage.miniCardShouldHaveProductPrice(expectedPrice),

                // Ship To
                () -> shoppingCartPage.shippingInformationShouldHaveAddress(data.shippingAddress()),

                // Shipping Method
                () -> shoppingCartPage.shippingInformationShouldHaveMethod(
                        data.shippingCarrier() + " - " + data.shippingMethodName()
                )
        );
    }

    @Test
    @DisplayName("Demo customer can place an order successfully")
    void shouldPlaceOrderForDemoCustomer() {
        clearCartForDemoCustomer();

        addFusionBackpackToCart();

        CartPage cartPage = page(CartPage.class);
        cartPage.openFullCart();

        ShoppingCartPage shoppingCartPage = page(ShoppingCartPage.class);
        shoppingCartPage.proceedToCheckout();

        shoppingCartPage.flatRateClick();
        shoppingCartPage.nextButton().click();
        shoppingCartPage.checkOutButtonClick();

        // Verify successful order placement.
        assertAll(
                () -> $(".checkout-success")
                        .shouldBe(visible),

                () -> $(".page-title .base")
                        .shouldHave(exactText("Thank you for your purchase!")),

                () -> $(".checkout-success .order-number")
                        .shouldBe(visible)
                        .shouldHave(matchText("\\d{9}")),

                () -> $(".checkout-success a.action.continue")
                        .shouldBe(visible)
                        .shouldHave(exactText("Continue Shopping"))
        );
    }
}