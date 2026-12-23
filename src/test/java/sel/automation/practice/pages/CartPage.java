package sel.automation.practice.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class CartPage {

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

    public String getProductPrice(String productName) {
        return $$(".cart.item")
                .findBy(Condition.text(productName))
                .$(".col.price .price")
                .shouldBe(visible)
                .getText();
    }

    public CartPage openFullCart() {
        open("https://demo.mage-os.org/checkout/cart/");
        return this;
    }

    public String getProductOption(String productName, String optionName) {
        SelenideElement product = $$(".cart.item")
                .findBy(text(productName));

        return product.$$(".item-options dt")
                .filterBy(exactText(optionName))
                .first()
                .shouldBe(visible)
                .sibling(0)
                .getText();
    }
}