package sel.automation.practice.components;

import sel.automation.practice.dto.TestUser;

public class TestUserFactory {

    private static final String NAME_CHARACTERS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    private final Helper helper = new Helper();

    public TestUser createTestUser() {
        return new TestUser(
                helper.generateRandomString(NAME_CHARACTERS, 8),
                helper.generateRandomString(NAME_CHARACTERS, 10),
                helper.generateValidEmail(),
                helper.generateValidPassword(12)
        );
    }
}