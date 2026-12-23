package sel.automation.practice.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class LoginPage {

    private static final String EMAIL_FIELD = ".login-container #email";
    private static final String PASSWORD_FIELD = ".login-container #password";
    private static final String SIGN_IN_BUTTON = ".login-container button.action.login.primary";
    private static final String SHOW_PASSWORD_CHECKBOX = "#show-password";
    private static final String EMAIL_VALIDATION_MESSAGE = ".login-container #email-error";
    private static final String PASSWORD_VALIDATION_MESSAGE = ".login-container #password-error";
    private static final String LOGIN_ERROR_MESSAGE = "div[data-bind*='prepareMessageForHtml']";

    public boolean isEmailFieldDisplayed() {
        return $(EMAIL_FIELD).isDisplayed();
    }

    public boolean isPasswordFieldDisplayed() {
        return $(PASSWORD_FIELD).isDisplayed();
    }

    public boolean isSignInButtonDisplayed() {
        return $(SIGN_IN_BUTTON).isDisplayed();
    }

    public LoginPage setEmail(String email) {
        $(EMAIL_FIELD).setValue(email);
        return this;
    }

    public LoginPage setPassword(String password) {
        $(PASSWORD_FIELD).setValue(password);
        return this;
    }

    public void clickSignIn() {
        $(SIGN_IN_BUTTON)
                .shouldBe(visible)
                .shouldBe(enabled);

        $(SIGN_IN_BUTTON).click();
    }

    public void signInAs(String email, String password) {
        setEmail(email)
                .setPassword(password)
                .clickSignIn();
        $("a[href*='/customer/account/logout/']").should(exist);
    }

    public String getEmailValue() {
        return $(EMAIL_FIELD).getValue();
    }

    public String getPasswordValue() {
        return $(PASSWORD_FIELD).getValue();
    }

    public void showPassword() {
        $(SHOW_PASSWORD_CHECKBOX).click();
    }

    public String getPasswordInputType() {
        return $(PASSWORD_FIELD).getAttribute("type");
    }

    public String getEmailValidationMessage() {
        return $(EMAIL_VALIDATION_MESSAGE)
                .shouldBe(visible)
                .shouldNotBe(Condition.empty)
                .getText();
    }

    public String getPasswordValidationMessage() {
        return $(PASSWORD_VALIDATION_MESSAGE)
                .shouldBe(visible)
                .shouldNotBe(Condition.empty)
                .getText();
    }

    public boolean isEmailValidationMessageDisplayed() {
        return $(EMAIL_VALIDATION_MESSAGE).exists()
                && $(EMAIL_VALIDATION_MESSAGE).isDisplayed();
    }

    public boolean isPasswordValidationMessageDisplayed() {
        return $(PASSWORD_VALIDATION_MESSAGE).exists()
                && $(PASSWORD_VALIDATION_MESSAGE).isDisplayed();
    }

    public String getLoginErrorMessage() {
        return $(LOGIN_ERROR_MESSAGE)
                .shouldBe(visible)
                .getText();
    }

    public SelenideElement getEmailValidationMessageElement() {
        return $(EMAIL_VALIDATION_MESSAGE);
    }
}