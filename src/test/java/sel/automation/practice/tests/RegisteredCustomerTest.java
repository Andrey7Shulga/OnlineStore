package sel.automation.practice.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import sel.automation.practice.components.Helper;
import sel.automation.practice.dto.TestUser;
import sel.automation.practice.pages.AccountDashboardPage;
import sel.automation.practice.pages.LoginPage;
import sel.automation.practice.pages.MainPage;

import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Registered Customer Tests")
public class RegisteredCustomerTest extends RegisteredCustomerBaseTest {

    @Test
    @DisplayName("Registered customer can log in successfully")
    void shouldLoginWithRegisteredCustomer() {
        loginAsRegisteredCustomer();

        AccountDashboardPage accountDashboardPage = new AccountDashboardPage();

        assertTrue(
                accountDashboardPage.getAccountInformation()
                        .contains(registeredUser.email()),
                "Account dashboard should display registered customer's email"
        );
    }

    @Test
    @DisplayName("Registered customer can log out successfully")
    void shouldLogoutRegisteredCustomer() {
        loginAsRegisteredCustomer();

        MainPage mainPage = MainPage.openHomePage();
        mainPage.clickCustomerMenu();
        mainPage.clickSignOut();

        assertAll(
                () -> assertTrue(
                        mainPage.isSignInLinkDisplayed(),
                        "Sign In link should be displayed after customer logout"
                ),
                () -> assertFalse(
                        mainPage.isCustomerMenuDisplayed(),
                        "Customer menu should not be displayed after logout"
                )
        );
    }

    @Test
    @DisplayName("Registered customer can log in again after logout")
    void shouldLoginAgainAfterLogout() {
        loginAsRegisteredCustomer();

        MainPage mainPage = MainPage.openHomePage();
        mainPage.clickCustomerMenu();
        mainPage.clickSignOut();

        loginAsRegisteredCustomer();

        assertCustomerIsLoggedIn(registeredUser, mainPage);
    }

    @Test
    @DisplayName("Registered customer cannot log in with an incorrect password")
    void shouldNotLoginWithIncorrectPassword() {
        MainPage.openHomePage().clickSignIn();
        LoginPage loginPage = page(LoginPage.class);
        loginPage
                .setEmail(registeredUser.email())
                .setPassword(new Helper().generateRandomString(20))
                .clickSignIn();

        assertEquals(
                "The account sign-in was incorrect or your account is disabled temporarily. Please wait and try again later.",
                loginPage.getLoginErrorMessage(),
                "Error message should be displayed for incorrect password"
        );
    }

    private void loginAsRegisteredCustomer() {
        MainPage.openHomePage().clickSignIn();

        LoginPage loginPage = new LoginPage();

        loginPage
                .setEmail(registeredUser.email())
                .setPassword(registeredUser.password());

        loginPage.clickSignIn();

        open("https://demo.mage-os.org/customer/account/");
    }

    private void assertCustomerIsLoggedIn(TestUser registeredUser, MainPage mainPage) {
        assertTrue(
                mainPage.isCustomerLoggedIn(registeredUser.email()),
                "Registered customer should be logged in"
        );

        mainPage.clickCustomerMenu();

        assertTrue(
                mainPage.isSignOutLinkDisplayed(),
                "Sign Out link should be displayed for logged-in customer"
        );
    }
}