package sel.automation.practice.tests;

import org.junit.jupiter.api.Test;
import sel.automation.practice.components.CustomerRegistration;
import sel.automation.practice.components.TestUserFactory;
import sel.automation.practice.dto.TestUser;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static sel.automation.practice.components.CustomerRegistration.ACCOUNT_REGISTERED;

class CreateAccountTest extends BaseTest {

    @Test
    void shouldRegisterNewCustomerAccount() {
        TestUser user = new TestUserFactory().createTestUser();
        CustomerRegistration.register(user);

        assertTrue(
                CustomerRegistration.isRegistrationSuccessful(),
                ACCOUNT_REGISTERED
        );
    }
}