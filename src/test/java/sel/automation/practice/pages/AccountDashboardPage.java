package sel.automation.practice.pages;

import static com.codeborne.selenide.Selenide.$;

/**
 * Page Object representing the customer's account dashboard (My Account page).
 *
 * Provides access to customer information displayed after successful login.
 * Contains page element locators and methods for retrieving account data.
 * Test assertions are intentionally kept outside this class.
 */
public class AccountDashboardPage {

    // Locator for the Account Information section containing the customer's name and email.
    private static final String ACCOUNT_EMAIL =
            ".block-dashboard-info .box-information .box-content p";

    /**
     * Returns the text displayed in the Account Information section.
     *
     * @return customer account information, including name and email
     */
    public String getAccountInformation() {
        return $(ACCOUNT_EMAIL).getText();
    }
}
