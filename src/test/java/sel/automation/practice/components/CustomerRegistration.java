package sel.automation.practice.components;

import com.codeborne.selenide.WebDriverRunner;
import sel.automation.practice.dto.TestUser;
import sel.automation.practice.pages.CreateAccountPage;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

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

    public static void waitForSuccessfulRegistration() {
        $("a[href*='/customer/account/logout/']")
                .should(exist.because(ACCOUNT_REGISTERED));
        webdriver().shouldNotHave(urlContaining("/customer/account/create"));
    }
}