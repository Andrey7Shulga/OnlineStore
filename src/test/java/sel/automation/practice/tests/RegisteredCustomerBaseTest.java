package sel.automation.practice.tests;

import org.junit.jupiter.api.BeforeAll;
import sel.automation.practice.components.CustomerRegistration;
import sel.automation.practice.components.TestUserFactory;
import sel.automation.practice.dto.TestUser;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public abstract class RegisteredCustomerBaseTest extends BaseTest {

    protected static TestUser registeredUser;

    @BeforeAll
    static void registerCustomer() {
        TestUser user = new TestUserFactory().createTestUser();

        try {
            CustomerRegistration.register(user);
            CustomerRegistration.waitForSuccessfulRegistration();
            registeredUser = user;
        } finally {
            closeWebDriver();
        }
    }
}