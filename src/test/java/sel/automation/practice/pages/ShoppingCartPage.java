package sel.automation.practice.pages;

import com.codeborne.selenide.SelenideElement;
import sel.automation.practice.dto.ExpectedCheckoutData;

import java.util.Objects;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class ShoppingCartPage {

    private static final String CART_URL = "https://demo.mage-os.org/checkout/cart/";
    private static final String REMOVE_BUTTON = "a.action.action-delete";
    private static final String EMPTY_CART_MESSAGE = ".cart-empty";
    private static final String PROCEED_TO_CHECKOUT_BUTTON = "button[data-role='proceed-to-checkout']";
    private static final String NEXT_BUTTON = "#shipping-method-buttons-container button[data-role='opc-continue']";
    private static final String CHECKOUT_BUTTON = "button.action.primary.checkout";

    public ShoppingCartPage openCart() {
        open(CART_URL);
        return this;
    }

    public ShoppingCartPage emptyCart() {

        while (!$$(REMOVE_BUTTON).isEmpty()) {
            SelenideElement removeButton = $$(REMOVE_BUTTON).first();
            removeButton.shouldBe(visible).click();
        }

        $(EMPTY_CART_MESSAGE).shouldBe(visible);

        return this;
    }

    public SelenideElement nextButton() {
        return $(NEXT_BUTTON)
                .shouldBe(visible);
    }

    public void checkOutButtonClick() {
        $(CHECKOUT_BUTTON)
                .shouldBe(enabled, visible)
                .click();
    }

    public void flatRateClick() {
        $("input[value='flatrate_flatrate']")
                .shouldBe(visible)
                .click();
    }

    public void expandItemsInCartSection() {
        SelenideElement element = $(".block.items-in-cart .title");
        element.shouldBe(visible);

        String isExpanded = element.getAttribute("aria-expanded");
        if (!Objects.equals(isExpanded, "true")) { element.click(); }

        $(".block.items-in-cart .content.minicart-items")
                .shouldBe(visible);
    }

    public void proceedToCheckout() {
        $(PROCEED_TO_CHECKOUT_BUTTON)
                .shouldBe(visible)
                .click();
    }

    public void expandOrderSummaryItems() {
        SelenideElement block = $(".opc-block-summary .items-in-cart");

        // A widget installs the attribute while initializing
        block.shouldHave(attribute("data-collapsible", "true"));

        if (!block.has(cssClass("active"))) {
            block.$(".title").click();
        }

        block.$(".content.minicart-items").shouldBe(visible);
    }

    public void shippingAddressShouldBeVisible() {
        $(".shipping-address-items .shipping-address-item.selected-item")
                .shouldBe(visible);
    }

    public void newAddressShouldHaveText(String text) {
        elementShouldHaveText("button.action-show-popup", text);
    }

    public void summaryShouldHaveProductName(String name) {
        elementShouldHaveText(".opc-block-summary .product-item-name", name);
    }

    public void summaryShouldHaveProductValue(String value) {
        elementShouldHaveText(".opc-block-summary .details-qty .value", value);
    }

    public void summaryShouldHaveProductPrice(String price) {
        elementShouldHaveText(".opc-block-summary .subtotal .price", price);
    }

    public void nextButtonShouldHaveText(String name) {
        elementShouldHaveText(NEXT_BUTTON, name);
    }

    public void shippingMethodShouldHaveSize(Integer size) {
        $$(".checkout-shipping-method input[type='radio']")
                .shouldHave(size(2));
    }

    public void billingAddressShouldHaveText(String text) {
        elementShouldHaveExactText(".billing-address-same-as-shipping-block label", text);
    }

    public void buttonActionShouldHaveText(String text) {
        elementShouldHaveExactText(CHECKOUT_BUTTON, text);
    }

    public void summaryShouldHaveExpectedPrice(String price) {
        elementShouldHaveExactText(".opc-block-summary .totals.sub .price", price);
    }

    public void summaryShouldHaveShippingPrice(String price) {
        elementShouldHaveExactText(".opc-block-summary .totals.shipping .price", price);
    }

    public void miniCardShouldHaveProductPrice(String price) {
        elementShouldHaveExactText(".opc-block-summary .minicart-items .subtotal .price", price);
    }

    public void shippingInformationShouldHaveAddress(String address) {
        elementShouldHaveExactText(".shipping-information .ship-to .shipping-information-content", address);
    }

    public void shippingInformationShouldHaveMethod(String text) {
        elementShouldHaveExactText(".shipping-information .ship-via .value", text);
    }

    public void billingAddressShouldBeSelected() {
        $("#billing-address-same-as-shipping-checkmo")
                .shouldBe(selected);
    }

    public void checkoutSuccessShouldBeVisible() {
        $(".checkout-success")
                .shouldBe(visible);
    }

    public void orderNumberShouldMatch(String expectedPattern) {
        $(".checkout-success .order-number")
                .shouldBe(visible)
                .shouldHave(matchText(expectedPattern));
    }

    public void continueShoppingButtonShouldHaveText(String text) {
        elementShouldHaveExactText(
                ".checkout-success a.action.continue",
                text
        );
    }

    public void pageTitleShouldHaveText(String text) {
        elementShouldHaveExactText(".page-title .base", text);
    }

    public ExpectedCheckoutData getExpectedCheckoutData() {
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

    private void elementShouldHaveText(String cssLocator, String text) {
        $(cssLocator)
                .shouldBe(visible)
                .shouldHave(text(text));
    }

    private void elementShouldHaveExactText(String cssLocator, String text) {
        $(cssLocator)
                .shouldBe(visible, enabled)
                .shouldHave(exactText(text));
    }
}