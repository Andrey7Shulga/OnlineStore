package sel.automation.practice.components;

import java.security.SecureRandom;

public class Helper {

    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final String SPECIAL_CHARACTERS = "!@#$%^&*";
    private static final String EMAIL_CHARACTERS = UPPERCASE + LOWERCASE + DIGITS;
    private static final String RANDOM_CHARACTERS = EMAIL_CHARACTERS + SPECIAL_CHARACTERS;

    private static final SecureRandom RANDOM = new SecureRandom();

    public String generateRandomString(int length) {
        return generateRandomString(RANDOM_CHARACTERS, length);
    }

    private String generateRandomString(String characters, int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Length must be greater than zero");
        }

        StringBuilder result = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int index = RANDOM.nextInt(characters.length());
            result.append(characters.charAt(index));
        }

        return result.toString();
    }

    public String generateValidEmail() {
        return "test-"
                + generateRandomString(EMAIL_CHARACTERS, 12)
                + "@example.com";
    }

    public String generateValidPassword(int length) {
        if (length < 8) {
            throw new IllegalArgumentException("Password length must be at least 8");
        }

        StringBuilder password = new StringBuilder(length);

        password.append(UPPERCASE.charAt(RANDOM.nextInt(UPPERCASE.length())));
        password.append(LOWERCASE.charAt(RANDOM.nextInt(LOWERCASE.length())));
        password.append(DIGITS.charAt(RANDOM.nextInt(DIGITS.length())));
        password.append(SPECIAL_CHARACTERS.charAt(
                RANDOM.nextInt(SPECIAL_CHARACTERS.length())
        ));

        password.append(
                generateRandomString(RANDOM_CHARACTERS, length - 4)
        );

        char[] characters = password.toString().toCharArray();

        for (int i = characters.length - 1; i > 0; i--) {
            int j = RANDOM.nextInt(i + 1);

            char temp = characters[i];
            characters[i] = characters[j];
            characters[j] = temp;
        }

        return new String(characters);
    }
}