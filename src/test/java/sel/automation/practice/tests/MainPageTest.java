package sel.automation.practice.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import sel.automation.practice.pages.MainPage;
import static com.codeborne.selenide.Selenide.webdriver;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Main Page Tests")
class MainPageTest extends BaseTest {

    @Test
    @DisplayName("Home page opens successfully")
    void homePageShouldBeOpened() {
        MainPage mainPage = MainPage.openHomePage();

        assertAll(
                () -> assertTrue(mainPage.isLogoDisplayed(), "Mage-OS logo should be displayed"),
                () -> assertFalse(mainPage.getPageTitle().isBlank(), "Page title should not be empty")
        );
    }

    @Test
    @DisplayName("Sign In link opens the login page")
    void signInLinkShouldOpenLoginPage() {
        MainPage.openHomePage().clickSignIn();

        assertTrue(
                webdriver().driver().url().contains("/customer/account/login"),
                "Login page should be opened after clicking Sign In"
        );
    }
}