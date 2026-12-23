package sel.automation.practice.tests;

import org.junit.jupiter.api.Test;
import sel.automation.practice.pages.CartPage;
import sel.automation.practice.pages.ShoppingCartPage;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.assertAll;

public class CheckoutTest extends BaseTest {

    @Test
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

                () -> $("#shipping-method-buttons-container button[data-role='opc-continue']")
                        .shouldBe(visible)
                        .shouldHave(text("Next"))
        );
    }
}