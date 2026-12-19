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
        return $("#send2").isDisplayed();
    }
}