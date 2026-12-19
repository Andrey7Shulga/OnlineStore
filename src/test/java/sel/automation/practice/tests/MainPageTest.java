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
        MainPage mainPage = MainPage.openHomePage();

        mainPage.clickSignIn();

        System.out.println("Current URL: " + webdriver().driver().url());
        System.out.println("Page title: " + title());
    }


    @Test
    void loginPageShouldDisplayLoginForm() {
        MainPage.openHomePage().clickSignIn();

        LoginPage loginPage = page(LoginPage.class);

        $$("input").forEach(input ->
                System.out.println(
                        "INPUT: id=" + input.getAttribute("id")
                                + ", name=" + input.getAttribute("name")
                                + ", type=" + input.getAttribute("type")
                )
        );

        assertAll(
                () -> assertTrue(loginPage.isEmailFieldDisplayed()),
                () -> assertTrue(loginPage.isPasswordFieldDisplayed()),
                () -> assertTrue(loginPage.isSignInButtonDisplayed())
        );
    }

}
