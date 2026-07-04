package edu.bfu.javacourse.library.validation;

import edu.bfu.javacourse.library.LibraryException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.regex.Pattern;

public final class LibraryValidators {

    private static final Pattern USERNAME = Pattern.compile("[A-Za-z0-9._-]{3,32}");
    private static final Pattern EMAIL = Pattern.compile("[^\\s@]+@[^\\s@]+\\.[^\\s@]+");
    private static final BigDecimal MAX_DEPOSIT = new BigDecimal("1000000.00");

    private LibraryValidators() {
    }

    public static String username(String raw) {
        String value = requiredText("username", raw, 32);
        if (!USERNAME.matcher(value).matches()) {
            throw new LibraryException(
                "Invalid username value '" + value
                    + "'. Expected 3-32 letters, digits, dots, underscores, or hyphens."
            );
        }
        return value;
    }

    public static String email(String raw) {
        String value = requiredText("email", raw, 254);
        if (!EMAIL.matcher(value).matches()) {
            throw new LibraryException(
                "Invalid email value '" + value + "'. Expected an address such as name@example.com."
            );
        }
        return value;
    }

    public static void password(char[] password) {
        if (password == null || password.length < 8 || password.length > 128) {
            int length = password == null ? 0 : password.length;
            throw new LibraryException(
                "Invalid password length '" + length + "'. Expected 8-128 characters."
            );
        }

        boolean hasLetter = false;
        boolean hasDigit = false;
        for (char character : password) {
            hasLetter |= Character.isLetter(character);
            hasDigit |= Character.isDigit(character);
        }
        if (!hasLetter || !hasDigit) {
            throw new LibraryException(
                "Invalid password. Expected at least one letter and one digit."
            );
        }
    }

    public static String title(String raw) {
        return singleLineText("title", raw, 200);
    }

    public static String author(String raw) {
        return singleLineText("author", raw, 120);
    }

    public static String content(String raw) {
        return requiredText("content", raw, 100_000);
    }

    public static BigDecimal positiveAmount(String raw) {
        if (raw == null || raw.isBlank()) {
            throw new LibraryException(
                "Invalid deposit amount ''. Expected a positive decimal with at most two fractional digits."
            );
        }

        final BigDecimal parsed;
        try {
            parsed = new BigDecimal(raw.trim());
        } catch (NumberFormatException exception) {
            throw new LibraryException(
                "Invalid deposit amount '" + raw
                    + "'. Expected a positive decimal with at most two fractional digits."
            );
        }

        if (parsed.compareTo(BigDecimal.ZERO) <= 0
            || parsed.stripTrailingZeros().scale() > 2
            || parsed.compareTo(MAX_DEPOSIT) > 0) {
            throw new LibraryException(
                "Invalid deposit amount '" + raw
                    + "'. Expected a value greater than 0 and at most 1000000.00 with two fractional digits."
            );
        }
        return parsed.setScale(2, RoundingMode.UNNECESSARY);
    }

    public static String isbn(String raw) {
        if (raw == null) {
            throw invalidIsbn("");
        }
        String compact = raw.replace("-", "").replace(" ", "").toUpperCase(Locale.ROOT);
        boolean valid = compact.length() == 10
            ? validIsbn10(compact)
            : compact.length() == 13 && validIsbn13(compact);
        if (!valid) {
            throw invalidIsbn(raw);
        }
        return compact;
    }

    public static String normalizeKey(String value) {
        if (value == null) {
            return "";
        }
        return value.trim().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT);
    }

    private static String requiredText(String field, String raw, int maxLength) {
        String value = raw == null ? "" : raw.trim();
        if (value.isEmpty() || value.length() > maxLength) {
            throw new LibraryException(
                "Invalid " + field + " value '" + value
                    + "'. Expected non-blank text of at most " + maxLength + " characters."
            );
        }
        return value;
    }

    private static String singleLineText(String field, String raw, int maxLength) {
        String value = requiredText(field, raw, maxLength);
        if (value.indexOf('\n') >= 0 || value.indexOf('\r') >= 0) {
            throw new LibraryException(
                "Invalid " + field + " value. Expected text on a single line."
            );
        }
        return value;
    }

    private static boolean validIsbn10(String value) {
        int sum = 0;
        for (int index = 0; index < value.length(); index++) {
            char character = value.charAt(index);
            int digit;
            if (index == 9 && character == 'X') {
                digit = 10;
            } else if (Character.isDigit(character)) {
                digit = character - '0';
            } else {
                return false;
            }
            sum += digit * (10 - index);
        }
        return sum % 11 == 0;
    }

    private static boolean validIsbn13(String value) {
        int sum = 0;
        for (int index = 0; index < value.length(); index++) {
            char character = value.charAt(index);
            if (!Character.isDigit(character)) {
                return false;
            }
            int digit = character - '0';
            sum += digit * (index % 2 == 0 ? 1 : 3);
        }
        return sum % 10 == 0;
    }

    private static LibraryException invalidIsbn(String value) {
        return new LibraryException(
            "Invalid ISBN value '" + value + "'. Expected a valid ISBN-10 or ISBN-13 checksum."
        );
    }
}
