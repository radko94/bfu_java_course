package edu.bfu.javacourse.hw03classes.task07;

import edu.bfu.javacourse.hw03classes.OutputFormats;
import edu.bfu.javacourse.hw03classes.ValidationException;

import java.math.BigDecimal;

public record Receipt(HomeworkDate date, BigDecimal amount, BigDecimal tax) {
    public Receipt {
        if (date == null) {
            throw new ValidationException("Invalid date value 'null'. Expected a valid date object.");
        }
        amount = requireNonNegative("amount", amount);
        tax = requireNonNegative("tax", tax);
    }

    public String formatForPrint() {
        return "Receipt[date=%s, amount=%s, tax=%s]"
                .formatted(date.formatForPrint(), OutputFormats.formatDecimal(amount), OutputFormats.formatDecimal(tax));
    }

    private static BigDecimal requireNonNegative(String fieldName, BigDecimal value) {
        if (value == null) {
            throw new ValidationException("Invalid " + fieldName + " value 'null'. Expected a decimal number.");
        }
        if (value.signum() < 0) {
            throw new ValidationException(
                    "Invalid " + fieldName + " value '%s'. Expected a decimal number greater than or equal to 0."
                            .formatted(value.toPlainString())
            );
        }
        return value;
    }
}
