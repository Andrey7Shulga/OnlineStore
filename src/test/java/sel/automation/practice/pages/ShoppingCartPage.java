package sel.automation.practice.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class ShoppingCartPage {

    private static final String CART_URL = "https://demo.mage-os.org/checkout/cart/";
    private static final String REMOVE_BUTTON = "a.action.action-delete";
    private static final String EMPTY_CART_MESSAGE = ".cart-empty";
    private static final String PROCEED_TO_CHECKOUT_BUTTON = "button[data-role='proceed-to-checkout']";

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

    public ShoppingCartPage removeItem(String productName) {
        SelenideElement item = $$(".cart.item")
                .findBy(Condition.text(productName));

        if (item.exists()) {
            item.$("a.action.action-delete")
                    .shouldBe(visible)
                    .click();

            item.should(disappear);
        }

        return this;
    }

    public boolean isCartEmpty() {
        return $(EMPTY_CART_MESSAGE).exists()
                && $(EMPTY_CART_MESSAGE).isDisplayed();
    }
}

