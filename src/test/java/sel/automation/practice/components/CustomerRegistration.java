package sel.automation.practice.components;

import sel.automation.practice.dto.TestUser;
import sel.automation.practice.pages.CreateAccountPage;

import static com.codeborne.selenide.Selenide.page;

public class CustomerRegistration {

    public static String ACCOUNT_REGISTERED = "Customer account should be registered successfully";

    public static void register(TestUser user) {
        CreateAccountPage registrationPage =
                CreateAccountPage.openCreateAccountPage();

        registrationPage
                .setFirstName(user.firstName())
                .setLastName(user.lastName())
                .setEmail(user.email())
                .setPassword(user.password())
                .setPasswordConfirmation(user.password())
                .clickCreateAccount();
    }

    public static boolean isRegistrationSuccessful() {
        return page(CreateAccountPage.class)
                .getSuccessMessage()
                .contains("Thank you for registering");
    }
}