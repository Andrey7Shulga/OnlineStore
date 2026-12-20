package sel.automation.practice.tests;

import org.junit.jupiter.api.Test;
import sel.automation.practice.components.Helper;
import sel.automation.practice.pages.LoginPage;
import sel.automation.practice.pages.MainPage;

import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.*;

class LoginPageTest extends BaseTest {

    private static final String REQUIRED_FIELD_MESSAGE = "This is a required field.";
    private static final String INVALID_EMAIL_MESSAGE =
            "Please enter a valid email address (Ex: johndoe@domain.com).";
    private static final String INVALID_CREDENTIALS_MESSAGE =
            "The account sign-in was incorrect or your account is disabled temporarily. Please wait and try again later.";

    private final Helper hp = new Helper();

    @Test
    void loginPageShouldDisplayLoginForm() {
        MainPage.openHomePage().clickSignIn();

        LoginPage loginPage = page(LoginPage.class);

        assertAll(
                () -> assertTrue(loginPage.isEmailFieldDisplayed()),
                () -> assertTrue(loginPage.isPasswordFieldDisplayed()),
                () -> assertTrue(loginPage.isSignInButtonDisplayed())
        );
    }

    @Test
    void loginFormShouldAcceptCredentials() {
        MainPage.openHomePage().clickSignIn();

        LoginPage loginPage = page(LoginPage.class);

        String email = "test@example.com";
        String password = "TestPassword123";

        loginPage
                .setEmail(email)
                .setPassword(password);

        assertAll(
                () -> assertEquals(email, loginPage.getEmailValue()),
                () -> assertEquals(password, loginPage.getPasswordValue())
        );
    }

    @Test
    void showPasswordCheckboxShouldRevealPassword() {
        MainPage.openHomePage().clickSignIn();

        LoginPage loginPage = page(LoginPage.class);

        loginPage.setPassword("TestPassword123");
        loginPage.showPassword();

        assertEquals(
                "text",
                loginPage.getPasswordInputType(),
                "Password field should become visible as text"
        );
    }

    @Test
    void emptyLoginFormShouldDisplayValidationMessages() {
        MainPage.openHomePage().clickSignIn();

        LoginPage loginPage = page(LoginPage.class);

        loginPage.clickSignIn();

        assertAll(
                () -> assertEquals(
                        REQUIRED_FIELD_MESSAGE,
                        loginPage.getEmailValidationMessage()
                ),
                () -> assertEquals(
                        REQUIRED_FIELD_MESSAGE,
                        loginPage.getPasswordValidationMessage()
                )
        );
    }

    @Test
    void invalidEmailShouldDisplayValidationMessage() {
        MainPage.openHomePage().clickSignIn();

        LoginPage loginPage = page(LoginPage.class);

        loginPage.setEmail(hp.generateRandomString(11));
        loginPage.clickSignIn();

        assertEquals(
                INVALID_EMAIL_MESSAGE,
                loginPage.getEmailValidationMessage()
        );
    }

    @Test
    void validEmailWithEmptyPasswordShouldDisplayPasswordValidationMessage() {
        MainPage.openHomePage().clickSignIn();

        LoginPage loginPage = page(LoginPage.class);

        loginPage.setEmail(hp.generateValidEmail());
        loginPage.clickSignIn();

        assertAll(
                () -> assertFalse(
                        loginPage.isEmailValidationMessageDisplayed(),
                        "Email validation message should not be displayed"
                ),
                () -> assertEquals(
                        REQUIRED_FIELD_MESSAGE,
                        loginPage.getPasswordValidationMessage()
                )
        );
    }

    @Test
    void emptyEmailWithValidPasswordShouldDisplayEmailValidationMessage() {
        MainPage.openHomePage().clickSignIn();

        LoginPage loginPage = page(LoginPage.class);

        loginPage.setPassword("TestPassword123");
        loginPage.clickSignIn();

        assertAll(
                () -> assertEquals(
                        REQUIRED_FIELD_MESSAGE,
                        loginPage.getEmailValidationMessage()
                ),
                () -> assertFalse(
                        loginPage.isPasswordValidationMessageDisplayed(),
                        "Password validation message should not be displayed"
                )
        );
    }

    @Test
    void emailValidationMessageShouldDisappearAfterCorrection() {
        MainPage.openHomePage().clickSignIn();

        LoginPage loginPage = page(LoginPage.class);

        loginPage.setEmail(hp.generateRandomString(8));
        loginPage.clickSignIn();

        assertEquals(
                INVALID_EMAIL_MESSAGE,
                loginPage.getEmailValidationMessage()
        );

        loginPage.setEmail(hp.generateValidEmail());
        loginPage.clickSignIn();

        assertFalse(
                loginPage.isEmailValidationMessageDisplayed(),
                "Email validation message should disappear after correction"
        );
    }

    @Test
    void invalidCredentialsShouldDisplayLoginErrorMessage() {
        MainPage.openHomePage().clickSignIn();

        LoginPage loginPage = page(LoginPage.class);

        loginPage.setEmail(hp.generateValidEmail())
                .setPassword(hp.generateRandomString(11))
                .clickSignIn();

        assertEquals(
                INVALID_CREDENTIALS_MESSAGE,
                loginPage.getLoginErrorMessage()
        );
    }
}