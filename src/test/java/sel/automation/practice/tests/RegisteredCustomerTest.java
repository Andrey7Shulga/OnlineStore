package sel.automation.practice.tests;

import org.junit.jupiter.api.Test;
import sel.automation.practice.pages.LoginPage;
import sel.automation.practice.pages.MainPage;

import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.*;

public class RegisteredCustomerTest extends RegisteredCustomerBaseTest {

    @Test
    void shouldLoginWithRegisteredCustomer() {
        MainPage.openHomePage().clickSignIn();

        LoginPage loginPage = page(LoginPage.class);

        loginPage
                .setEmail(registeredUser.email())
                .setPassword(registeredUser.password())
                .clickSignIn();

        assertEquals(
                "Welcome, " + registeredUser.firstName() + " " + registeredUser.lastName() + "!",
                MainPage.openHomePage().getLoggedInCustomerName(),
                "Registered customer should be logged in"
        );
    }
}