package sel.automation.practice.tests;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import sel.automation.practice.components.CustomerRegistration;
import sel.automation.practice.components.TestUserFactory;
import sel.automation.practice.dto.TestUser;
import sel.automation.practice.pages.LoginPage;
import sel.automation.practice.pages.MainPage;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.*;
import static sel.automation.practice.components.CustomerRegistration.ACCOUNT_REGISTERED;

public class RegisteredCustomerTest extends BaseTest {

    protected static TestUser registeredUser;

    @BeforeAll
    static void registerCustomer() {
        TestUser user = new TestUserFactory().createTestUser();

        try {
            CustomerRegistration.register(user);

            assertTrue(
                    CustomerRegistration.isRegistrationSuccessful(),
                    ACCOUNT_REGISTERED
            );

            registeredUser = user;
        } finally {
            closeWebDriver();
        }
    }

    @Test
    void shouldCreateRegisteredUserForTests() {
        assertNotNull(registeredUser, "Registered user should be initialized");
        assertFalse(registeredUser.email().isBlank());
        assertFalse(registeredUser.password().isBlank());
    }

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
