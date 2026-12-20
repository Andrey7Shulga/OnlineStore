package sel.automation.practice.tests;

import org.junit.jupiter.api.Test;
import sel.automation.practice.components.Helper;
import sel.automation.practice.dto.TestUser;
import sel.automation.practice.pages.LoginPage;
import sel.automation.practice.pages.MainPage;

import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.*;

public class RegisteredCustomerTest extends RegisteredCustomerBaseTest {

    @Test
    void shouldLoginWithRegisteredCustomer() {
        loginAsRegisteredCustomer();
        assertCustomerIsLoggedIn(registeredUser);
    }

    @Test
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
    void shouldLoginAgainAfterLogout() {
        loginAsRegisteredCustomer();

        MainPage mainPage = MainPage.openHomePage();
        mainPage.clickCustomerMenu();
        mainPage.clickSignOut();

        loginAsRegisteredCustomer();

        assertCustomerIsLoggedIn(registeredUser);
    }

    @Test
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

        page(LoginPage.class)
                .setEmail(registeredUser.email())
                .setPassword(registeredUser.password())
                .clickSignIn();
    }

    private void assertCustomerIsLoggedIn(TestUser registeredUser) {
        assertEquals(
                "Welcome, " + registeredUser.firstName() + " " + registeredUser.lastName() + "!",
                MainPage.openHomePage().getLoggedInCustomerName(),
                "Registered customer should be logged in"
        );
    }
}