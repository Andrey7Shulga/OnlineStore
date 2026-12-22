package sel.automation.practice.pages;

import static com.codeborne.selenide.Selenide.*;

public class CreateAccountPage {

    private static final String CREATE_ACCOUNT_URL = "https://demo.mage-os.org/customer/account/create/";

    private static final String FIRST_NAME_FIELD = "#firstname";
    private static final String LAST_NAME_FIELD = "#lastname";
    private static final String EMAIL_FIELD = "#email_address";
    private static final String PASSWORD_FIELD = "#password";
    private static final String PASSWORD_CONFIRMATION_FIELD = "#password-confirmation";
    private static final String CREATE_ACCOUNT_BUTTON = "button.submit";
    private static final String ACCOUNT_DASHBOARD = "body.account.customer-account-index";
    private static final String SIGN_OUT_LINK = "a[href*='/customer/account/logout/']";

    public static CreateAccountPage openCreateAccountPage() {
        open(CREATE_ACCOUNT_URL);
        return page(CreateAccountPage.class);
    }

    public CreateAccountPage setFirstName(String firstName) {
        $(FIRST_NAME_FIELD).setValue(firstName);
        return this;
    }

    public CreateAccountPage setLastName(String lastName) {
        $(LAST_NAME_FIELD).setValue(lastName);
        return this;
    }

    public CreateAccountPage setEmail(String email) {
        $(EMAIL_FIELD).setValue(email);
        return this;
    }

    public CreateAccountPage setPassword(String password) {
        $(PASSWORD_FIELD).setValue(password);
        return this;
    }

    public CreateAccountPage setPasswordConfirmation(String password) {
        $(PASSWORD_CONFIRMATION_FIELD).setValue(password);
        return this;
    }

    public void clickCreateAccount() {
        $(CREATE_ACCOUNT_BUTTON).click();
    }
}