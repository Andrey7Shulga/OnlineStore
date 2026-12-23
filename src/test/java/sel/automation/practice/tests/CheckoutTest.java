package sel.automation.practice.tests;

import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import sel.automation.practice.dto.ExpectedCheckoutData;
import sel.automation.practice.pages.CartPage;
import sel.automation.practice.pages.ShoppingCartPage;

import static com.codeborne.selenide.CollectionCondition.size;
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
        $(".opc-block-summary .items-in-cart .title")
                .shouldBe(visible)
                .click();

        assertAll(
                // Shipping Address
                () -> $(".shipping-address-items .shipping-address-item.selected-item")
                        .shouldBe(visible),

                () -> $("button.action-show-popup")
                        .shouldBe(visible)
                        .shouldHave(text("New Address")),

                // Order Summary
                () -> $(".opc-block-summary .product-item-name")
                        .shouldHave(text(NON_CONFIGURABLE_PRODUCT)),

                () -> $(".opc-block-summary .details-qty .value")
                        .shouldHave(text(expectedQuantity)),

                () -> $(".opc-block-summary .subtotal .price")
                        .shouldHave(text(expectedPrice)),

                // Shipping Methods
                () -> $$(".checkout-shipping-method input[type='radio']")
                        .shouldHave(size(2)),

                () -> $(NEXT_BUTTON)
                        .shouldBe(visible)
                        .shouldHave(text("Next"))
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

        $("input[value='flatrate_flatrate']")
                .shouldBe(visible)
                .click();

        // Expected shipping data
        ExpectedCheckoutData data = getExpectedCheckoutData();

        $(NEXT_BUTTON)
                .shouldBe(visible)
                .click();

        // Expand the "Items in Cart" section to display product details.
        $(".block.items-in-cart .title")
                .shouldBe(visible)
                .click();
        $(".block.items-in-cart .content.minicart-items")
                .shouldBe(visible);

        assertAll(
                // Billing address
                () -> $(".billing-address-same-as-shipping-block label")
                        .shouldBe(visible)
                        .shouldHave(exactText(
                                "My billing and shipping address are the same"
                        )),

                () -> $("#billing-address-same-as-shipping-checkmo")
                        .shouldBe(selected),

                // Place Order Button
                () -> $("button.action.primary.checkout")
                        .shouldBe(visible)
                        .shouldBe(enabled)
                        .shouldHave(exactText("Place Order")),

                // Cart Subtotal
                () -> $(".opc-block-summary .totals.sub .price")
                        .shouldHave(exactText(expectedPrice)),

                // Shipping
                () -> $(".opc-block-summary .totals.shipping .price")
                        .shouldHave(exactText(data.shippingPrice())),

                // Item in Cart
                () -> $(".opc-block-summary .product-item-name")
                        .shouldHave(exactText(NON_CONFIGURABLE_PRODUCT)),

                () -> $(".opc-block-summary .details-qty .value")
                        .shouldHave(exactText(expectedQuantity)),

                () -> $(".opc-block-summary .minicart-items .subtotal .price")
                        .shouldHave(exactText(expectedPrice)),

                // Ship To
                () -> $(".shipping-information .ship-to .shipping-information-content")
                        .shouldHave(exactText(data.shippingAddress())),

                // Shipping Method
                () -> $(".shipping-information .ship-via .value")
                        .shouldHave(exactText(
                                data.shippingCarrier() + " - " + data.shippingMethodName()
                        ))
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

        $("input[value='flatrate_flatrate']")
                .shouldBe(visible)
                .click();

        $(NEXT_BUTTON)
                .shouldBe(visible)
                .click();

        $("button.action.primary.checkout")
                .shouldBe(visible)
                .shouldBe(enabled)
                .click();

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

    private ExpectedCheckoutData getExpectedCheckoutData() {
        SelenideElement selectedShippingMethod =
                $("input[name^='ko_unique_']:checked");

        return new ExpectedCheckoutData(
                $(".shipping-address-item.selected-item")
                        .shouldBe(visible)
                        .getText(),
                selectedShippingMethod.closest("tr")
                        .$(".col-price .price")
                        .getText(),
                selectedShippingMethod.closest("tr")
                        .$(".col-method[id^='label_method_']")
                        .getText(),
                selectedShippingMethod.closest("tr")
                        .$(".col-carrier")
                        .getText()
        );
    }
}