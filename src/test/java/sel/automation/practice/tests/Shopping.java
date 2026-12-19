package sel.automation.practice.tests;

import org.junit.jupiter.api.Test;
import sel.automation.practice.pages.CartPage;
import sel.automation.practice.pages.MainPage;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static sel.automation.practice.pages.CartPage.enterToCartPage;
import static sel.automation.practice.pages.CartPage.orderTotalCost;
import static sel.automation.practice.pages.MainPage.enterToMainPage;

public class Shopping extends BaseTest {

    MainPage mainPage = new MainPage();
    CartPage cartPage = new CartPage();

    private String url = "http://automationpractice.com/index.php";
    private String myLogIn = "ray_sun@mail.ru";
    private String myPassword = "12345";
    private String userName = "And And";
    private String shippingOptIsCheckedValue = "true";
    private String confirmationPageTextOne = "BANK-WIRE PAYMENT.";
    private String confirmationPageTextTwo = "ORDER CONFIRMATION";
    private int itemNumbers = 3;

    @Test
    public void chain() {

        open(url);

        enterToMainPage()
                .logIn(myLogIn, myPassword);
        assertEquals(userName, mainPage.getCurrentLogin());

        enterToMainPage()
                .firstItemToChoose()
                .secondItemToChoose()
                .thirdItemToChoose();

        assertEquals(itemNumbers, mainPage.checkCartSize());

        enterToMainPage()
                .checkCartList();
        assertEquals(mainPage.getItemList(), mainPage.getCartList());
        enterToMainPage()
                .orderProcessing();

        enterToCartPage()
                .shoppingCartIsVisible();

        assertEquals(itemNumbers, cartPage.getShoppingCartNumberOfOrders());

        enterToCartPage()
                .clickToProceedToCheckOutButton();

        assertEquals(userName, cartPage.checkDeliveryAddressName());
        assertEquals(userName, cartPage.checkBillingAddressName());

        enterToCartPage()
                .clickToProcessAddressButton();

        assertEquals(shippingOptIsCheckedValue, cartPage.shippingOptionIsChecked());

        enterToCartPage()
                .completeShippingOptions()
                .clickToProcessCarrierButton();

        assertEquals(itemNumbers, cartPage.totalNumberOfOrders());

        assertEquals(mainPage.getCartList(), cartPage.getOrderList());
        enterToCartPage()
                .payByBankWireClick();

        assertEquals(cartPage.totalSumCounting(), cartPage.totalUserCost());
        assertEquals(confirmationPageTextOne, cartPage.orderSummaryText());
        assertEquals(orderTotalCost.get(2), cartPage.bankWirePaymentConfirmation());

        enterToCartPage()
                .confirmMyOrder();

        assertEquals(confirmationPageTextTwo, cartPage.orderConfirmationSubPage());
        assertEquals(orderTotalCost.get(2), cartPage.finalAmountConfirmation());

        enterToMainPage()
                .logOut()
                .isLogOutCorrect();
    }
}