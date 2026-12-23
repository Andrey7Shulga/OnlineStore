package sel.automation.practice.tests;

import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.Test;
import sel.automation.practice.pages.CartPage;
import sel.automation.practice.pages.ShoppingCartPage;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.assertAll;

public class CheckoutTest extends BaseTest {

    private static String NEXT_BUTTON = "#shipping-method-buttons-container button[data-role='opc-continue']";
    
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

                () -> $(NEXT_BUTTON)
                        .shouldBe(visible)
                        .shouldHave(text("Next"))
        );
    }

    @Test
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

        // Expected shipping address
        String expectedShippingAddress =
                $(".shipping-address-item.selected-item")
                        .shouldBe(visible)
                        .getText();

        // Expected shipping method
        SelenideElement selectedShippingMethod =
                $("input[name^='ko_unique_']:checked");

        String expectedShippingPrice =
                selectedShippingMethod.closest("tr")
                        .$(".col-price .price")
                        .getText();

        String expectedShippingMethodName =
                selectedShippingMethod.closest("tr")
                        .$(".col-method[id^='label_method_']")
                        .getText();

        String expectedShippingCarrier =
                selectedShippingMethod.closest("tr")
                        .$(".col-carrier")
                        .getText();

        $(NEXT_BUTTON)
                .shouldBe(visible)
                .click();

        // Expand the "Items in Cart" section to display product details.
        $(".block.items-in-cart .title")
                .shouldBe(visible)
                .click();
        $(".block.items-in-cart .content.minicart-items")
                .shouldBe(visible);


        $(".billing-address-same-as-shipping-block label")
                .shouldBe(visible)
                .shouldHave(exactText(
                        "My billing and shipping address are the same"
                ));
        $("#billing-address-same-as-shipping-checkmo")
                .shouldBe(selected);
        $("button.action.primary.checkout")
                .shouldBe(visible)
                .shouldBe(enabled)
                .shouldHave(exactText("Place Order"));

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
                        .shouldHave(exactText(expectedShippingPrice)),

                // Item in Cart
                () -> $(".opc-block-summary .product-item-name")
                        .shouldHave(exactText(NON_CONFIGURABLE_PRODUCT)),

                () -> $(".opc-block-summary .details-qty .value")
                        .shouldHave(exactText(expectedQuantity)),

                () -> $(".opc-block-summary .minicart-items .subtotal .price")
                        .shouldHave(exactText(expectedPrice)),

                // Ship To
                () -> $(".shipping-information .ship-to .shipping-information-content")
                        .shouldHave(exactText(expectedShippingAddress)),

                // Shipping Method
                () -> $(".shipping-information .ship-via .value")
                        .shouldHave(exactText(
                                expectedShippingCarrier + " - " + expectedShippingMethodName
                        ))
        );
    }
}