package utils;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class RandomString {
    private static final SecureRandom RANDOM = new SecureRandom();

    public static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    public static final String DIGITS = "0123456789";

    public static class Rule {
        private final Predicate<String> validator;
        private final String requiredChars;

        public Rule(Predicate<String> validator, String requiredChars) {
            this.validator = validator;
            this.requiredChars = requiredChars;
        }

        public Predicate<String> getValidator() {
            return validator;
        }

        public String getRequiredChars() {
            return requiredChars;
        }
    }

    public static char getRandomCharFromString(String str) {
        if (str == null || str.isEmpty()) return 'a';
        return str.charAt(RANDOM.nextInt(str.length()));
    }

    public static String shuffleString(String str) {
        char[] chars = str.toCharArray();
        for (int i = chars.length - 1; i > 0; i--) {
            int j = RANDOM.nextInt(i + 1);
            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
        }
        return new String(chars);
    }

    public static boolean validate(String str, List<Rule> rules) {
        for (Rule rule : rules) {
            if (!rule.getValidator().test(str)) {
                return false;
            }
        }
        return true;
    }

    public static String generate(List<Rule> rules, int minLength, int maxLength, int maxAttempts) {
        if (minLength < 1 || maxLength < 1 || minLength > maxLength || maxAttempts < 1) {
            throw new IllegalArgumentException(String.format("minLength=%s or maxLength=%s or maxAttempts=%s incorrect",
                    minLength, maxLength, maxAttempts));
        }

        StringBuilder allCharsBuilder = new StringBuilder();
        for (Rule rule : rules) {
            if (rule.requiredChars != null) {
                allCharsBuilder.append(rule.requiredChars);
            }
        }

        String allChars = allCharsBuilder.chars().distinct()
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append).toString();

        for (int attempt = 0; attempt < maxAttempts; attempt++) {
            int length = minLength + RANDOM.nextInt(maxLength - minLength + 1);
            List<Character> guaranteedChars = new ArrayList<>();

            for (Rule rule : rules) {
                char requiredChar = getRandomCharFromString(rule.requiredChars);
                guaranteedChars.add(requiredChar);
            }

            StringBuilder result = new StringBuilder();
            for (Character guaranteed : guaranteedChars) {
                result.append(guaranteed);
            }

            for (int i = guaranteedChars.size(); i < length; i++) {
                result.append(getRandomCharFromString(allChars));
            }

            String candidate = shuffleString(result.toString());
            if (validate(candidate, rules)) {
                return candidate;
            }
        }
        throw new IllegalStateException("Не удалось сгенерировать строку за " + maxAttempts + " попыток");
    }

    public static String generateLowerCaseString(int minLength, int maxLength) {
        int length = minLength + RANDOM.nextInt(maxLength - minLength + 1);
        StringBuilder candidate = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = RANDOM.nextInt(LOWERCASE.length());
            candidate.append(LOWERCASE.charAt(index));
        }
        return candidate.toString();
    }
}
