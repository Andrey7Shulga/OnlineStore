package sel.automation.practice.components;

import com.codeborne.selenide.WebDriverRunner;
import sel.automation.practice.dto.TestUser;
import sel.automation.practice.pages.CreateAccountPage;

import static com.codeborne.selenide.Selenide.$;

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
        return WebDriverRunner.url().contains("/customer/account/")
                && $("a[href*='/customer/account/logout/']").exists();
    }
}