package sel.automation.practice.pages;

import static com.codeborne.selenide.Selenide.*;

public class LoginPage {

    public boolean isEmailFieldDisplayed() {
        return $("#email").isDisplayed();
    }

    public boolean isPasswordFieldDisplayed() {
        return $("#password").isDisplayed();
    }

    public boolean isSignInButtonDisplayed() {
        return $("button.login").isDisplayed();
    }

    public LoginPage setEmail(String email) {
        $("#email").setValue(email);
        return this;
    }

    public LoginPage setPassword(String password) {
        $("#password").setValue(password);
        return this;
    }

    public void clickSignIn() {
        $("#send2").click();
    }

    public String getEmailValue() {
        return $("#email").getValue();
    }

    public String getPasswordValue() {
        return $("#password").getValue();
    }

    public void showPassword() {
        $("#show-password").click();
    }

    public String getPasswordInputType() {
        return $("#password").getAttribute("type");
    }

    public String getEmailValidationMessage() {
        return $("#email-error").getText();
    }

    public String getPasswordValidationMessage() {
        return $("#password-error").getText();
    }

    public boolean isEmailValidationMessageDisplayed() {
        return $("#email-error").exists();
    }

    public boolean isPasswordValidationMessageDisplayed() {
        return $("#password-error").exists();
    }
}