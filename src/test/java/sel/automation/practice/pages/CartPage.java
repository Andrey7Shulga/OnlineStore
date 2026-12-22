package sel.automation.practice.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class CartPage {

    private final SelenideElement MINI_CART = $("#mini-cart");

    public CartPage openMiniCart() {
        $(".showcart").click();
        MINI_CART.shouldBe(visible);
        return this;
    }

    public boolean isProductInCart(String productName) {
        return $$(".cart.item .product-item-name a")
                .findBy(exactText(productName))
                .shouldBe(visible)
                .exists();
    }

    public String getProductQuantity(String productName) {
        return $$(".cart.item")
                .findBy(Condition.text(productName))
                .$("input[data-role='cart-item-qty']")
                .shouldBe(visible)
                .getValue();
    }

    public CartPage openFullCart() {
        open("https://demo.mage-os.org/checkout/cart/");
        return this;
    }
}