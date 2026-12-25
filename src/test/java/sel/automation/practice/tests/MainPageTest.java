package sel.automation.practice.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import sel.automation.practice.pages.MainPage;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Main Page Tests")
class MainPageTest extends BaseTest {

    private MainPage mainPage;

    @BeforeEach
    void openMainPage() {
        mainPage = MainPage.openHomePage();
    }

    @Test
    @DisplayName("Home page opens successfully")
    void homePageShouldBeOpened() {
        mainPage = MainPage.openHomePage();

        assertAll(
                () -> assertTrue(mainPage.isLogoDisplayed(), "Mage-OS logo should be displayed"),
                () -> assertFalse(mainPage.getPageTitle().isBlank(), "Page title should not be empty")
        );
    }

    @Test
    @DisplayName("Sign In link opens the login page")
    void signInLinkShouldOpenLoginPage() {
        mainPage = MainPage.openHomePage();
        mainPage.clickSignIn();
        mainPage.mainPageShouldHaveUrl();
    }
}