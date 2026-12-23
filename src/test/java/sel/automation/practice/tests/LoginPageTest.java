package sel.automation.practice.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sel.automation.practice.components.Helper;
import sel.automation.practice.pages.LoginPage;
import sel.automation.practice.pages.MainPage;

import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.*;

class LoginPageTest extends BaseTest {

    private static final String TEST_PASSWORD = "TestPassword123";
    private static final String REQUIRED_FIELD_MESSAGE = "This is a required field.";
    private static final String INVALID_EMAIL_MESSAGE =
            "Please enter a valid email address (Ex: johndoe@domain.com).";
    private static final String INVALID_CREDENTIALS_MESSAGE =
            "The account sign-in was incorrect or your account is disabled temporarily. Please wait and try again later.";

    private final Helper hp = new Helper();
    private LoginPage loginPage;

    @BeforeEach
    public void goToLoginPage() {
        MainPage.openHomePage().clickSignIn();
        loginPage = page(LoginPage.class);
    }

    @Test
    void loginPageShouldDisplayLoginForm() {
        assertAll(
                () -> assertTrue(loginPage.isEmailFieldDisplayed()),
                () -> assertTrue(loginPage.isPasswordFieldDisplayed()),
                () -> assertTrue(loginPage.isSignInButtonDisplayed())
        );
    }

    @Test
    void loginFormShouldAcceptCredentials() {
        String email = "test@example.com";
        String password = TEST_PASSWORD;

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
        loginPage.setPassword(TEST_PASSWORD);
        loginPage.showPassword();

        assertEquals(
                "text",
                loginPage.getPasswordInputType(),
                "Password field should become visible as text"
        );
    }

    @Test
    void emptyLoginFormShouldDisplayValidationMessages() {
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
        loginPage.setEmail(hp.generateRandomString(11));
        loginPage.clickSignIn();

        assertEquals(
                INVALID_EMAIL_MESSAGE,
                loginPage.getEmailValidationMessage()
        );
    }

    @Test
    void validEmailWithEmptyPasswordShouldDisplayPasswordValidationMessage() {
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
        loginPage.setPassword(TEST_PASSWORD);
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
        loginPage.setEmail(hp.generateValidEmail())
                .setPassword(hp.generateRandomString(11))
                .clickSignIn();

        assertEquals(
                INVALID_CREDENTIALS_MESSAGE,
                loginPage.getLoginErrorMessage()
        );
    }
}