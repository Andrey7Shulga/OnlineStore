package sel.automation.practice.pages;

import static com.codeborne.selenide.Selenide.*;

public class LoginPage {

    private static final String EMAIL_FIELD = "#email";
    private static final String PASSWORD_FIELD = "#password";
    private static final String SIGN_IN_BUTTON = "button.login";
    private static final String SHOW_PASSWORD_CHECKBOX = "#show-password";
    private static final String EMAIL_VALIDATION_MESSAGE = "#email-error";
    private static final String PASSWORD_VALIDATION_MESSAGE = "#password-error";
    private static final String LOGIN_ERROR_MESSAGE = ".message-error";
    private static final String INVALID_CREDENTIALS_MESSAGE =
            "The account sign-in was incorrect or your account is disabled temporarily. Please wait and try again later.";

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
        $(SIGN_IN_BUTTON).click();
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
        return $(EMAIL_VALIDATION_MESSAGE).getText();
    }

    public String getPasswordValidationMessage() {
        return $(PASSWORD_VALIDATION_MESSAGE).getText();
    }

    public boolean isEmailValidationMessageDisplayed() {
        return $(EMAIL_VALIDATION_MESSAGE).exists();
    }

    public boolean isPasswordValidationMessageDisplayed() {
        return $(PASSWORD_VALIDATION_MESSAGE).exists();
    }

    public String getLoginErrorMessage() {
        return $(LOGIN_ERROR_MESSAGE).getText();
    }
}