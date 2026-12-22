package sel.automation.practice.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class CartPage {

    private final SelenideElement miniCart = $("#mini-cart");

    public CartPage openMiniCart() {
        $(".showcart").click();
        miniCart.shouldBe(visible);
        return this;
    }

    public boolean isProductInCart(String productName) {
        return $$("#mini-cart li.product-item")
                .findBy(text(productName))
                .exists();
    }

    public String getProductQuantity(String productName) {
        SelenideElement productItem = $$("#mini-cart li.product-item")
                .findBy(text(productName));

        return productItem.$("input.cart-item-qty")
                .shouldBe(visible)
                .getValue();
    }
}