package edu.bfu.javacourse.hw02methods.task04;

import edu.bfu.javacourse.hw02methods.ValidationException;

import java.math.BigDecimal;

public final class Trip {
    static final BigDecimal BED_PRICE = new BigDecimal("50.00");

    private Trip() {
    }

    public static BigDecimal calcPrice(int days, int beds, BigDecimal ticket) {
        validatePositive("days", days);
        validatePositive("beds", beds);
        if (ticket.signum() < 0) {
            throw new ValidationException(
                    "Invalid ticket value '" + ticket.toPlainString() + "'. Expected a non-negative decimal number."
            );
        }

        BigDecimal accommodation = BED_PRICE
                .multiply(BigDecimal.valueOf(beds))
                .multiply(BigDecimal.valueOf(days));
        BigDecimal returnTicketCost = ticket.multiply(BigDecimal.valueOf(2L));
        return accommodation.add(returnTicketCost);
    }

    private static void validatePositive(String fieldName, int value) {
        if (value <= 0) {
            throw new ValidationException(
                    "Invalid " + fieldName + " value '" + value + "'. Expected a positive integer."
            );
        }
    }
}
