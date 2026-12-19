package sel.automation.practice.tests;

import org.junit.jupiter.api.Test;
import sel.automation.practice.pages.MainPage;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.page;
import sel.automation.practice.pages.LoginPage;

import static org.junit.jupiter.api.Assertions.*;

class MainPageTest extends BaseTest {

    @Test
    void homePageShouldBeOpened() {
        MainPage mainPage = MainPage.openHomePage();

        assertTrue(mainPage.isLogoDisplayed(),
                "Mage-OS logo should be displayed");

        assertFalse(mainPage.getPageTitle().isBlank(),
                "Page title should not be empty");
    }

    @Test
    void signInLinkShouldOpenLoginPage() {
        MainPage.openHomePage().clickSignIn();

        assertTrue(
                webdriver().driver().url().contains("/customer/account/login"),
                "Login page should be opened after clicking Sign In"
        );
    }

    @Test
    void loginPageShouldDisplayLoginForm() {

        MainPage.openHomePage().clickSignIn();

        LoginPage loginPage = page(LoginPage.class);

        assertAll(
                () -> assertTrue(loginPage.isEmailFieldDisplayed()),
                () -> assertTrue(loginPage.isPasswordFieldDisplayed()),
                () -> assertTrue(loginPage.isSignInButtonDisplayed())
        );
    }

}
