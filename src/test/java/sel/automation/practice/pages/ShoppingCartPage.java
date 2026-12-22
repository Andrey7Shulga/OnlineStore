package sel.automation.practice.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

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

    public ShoppingCartPage emptyCart() {
        while (!$$(REMOVE_BUTTON).isEmpty()) {
            SelenideElement removeButton = $$(REMOVE_BUTTON).first();

            removeButton.shouldBe(visible).click();
            removeButton.should(disappear);
        }

        return this;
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

