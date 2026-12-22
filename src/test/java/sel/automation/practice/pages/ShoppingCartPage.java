package sel.automation.practice.pages;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class ShoppingCartPage {

    private static final String CART_URL = "https://demo.mage-os.org/checkout/cart/";

    private static final String REMOVE_BUTTON = "a.action.action-delete";

    private static final String EMPTY_CART_MESSAGE = ".cart-empty";

    public ShoppingCartPage openCart() {
        open(CART_URL);
        return this;
    }

    public ShoppingCartPage removeItemIfPresent() {
        if (!$$(REMOVE_BUTTON).isEmpty()) {
            $$(REMOVE_BUTTON)
                    .first()
                    .shouldBe(visible)
                    .click();
        }

        return this;
    }

    public boolean isCartEmpty() {
        return $(EMPTY_CART_MESSAGE).exists()
                && $(EMPTY_CART_MESSAGE).isDisplayed();
    }
}

