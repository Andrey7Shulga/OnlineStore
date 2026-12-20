package sel.automation.practice.components;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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

    public String generateRandomString(String characters, int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Length must be greater than zero");
        }

        if (characters == null || characters.isEmpty()) {
            throw new IllegalArgumentException("Characters must not be null or empty");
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

        List<String> characters = new ArrayList<>(length);
        List.of(UPPERCASE, LOWERCASE, DIGITS, SPECIAL_CHARACTERS)
                .forEach(group -> characters.add(randomChar(group)));

        while (characters.size() < length) {
            characters.add(randomChar(RANDOM_CHARACTERS));
        }

        Collections.shuffle(characters, RANDOM);

        return String.join("", characters);
    }

    private String randomChar(String source) {
        return String.valueOf(source.charAt(RANDOM.nextInt(source.length())));
    }
}