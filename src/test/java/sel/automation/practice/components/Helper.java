package sel.automation.practice.components;

import java.security.SecureRandom;

public class Helper {

    private static final String RANDOM_CHARACTERS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*";

    private static final SecureRandom RANDOM = new SecureRandom();

    public String generateRandomString(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Length must be greater than zero");
        }

        StringBuilder result = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int index = RANDOM.nextInt(RANDOM_CHARACTERS.length());
            result.append(RANDOM_CHARACTERS.charAt(index));
        }

        return result.toString();
    }

    public String generateValidEmail() {
        return "test-"
                + generateRandomString(12)
                + "@example.com";
    }
}