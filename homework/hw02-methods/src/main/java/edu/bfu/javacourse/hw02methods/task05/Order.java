package edu.bfu.javacourse.hw02methods.task05;

import edu.bfu.javacourse.hw02methods.ValidationException;

import java.math.BigDecimal;

public final class Order {
    static final BigDecimal DELIVERY_PRICE = new BigDecimal("5.00");

    private Order() {
    }

    public static BigDecimal calcPrice(
            BigDecimal pizzaPrice,
            int pizzaAmount,
            BigDecimal drinkPrice,
            int drinksAmount
    ) {
        validateNonNegative("pizza_price", pizzaPrice);
        validateNonNegative("pizza_amount", pizzaAmount);
        validateNonNegative("drink_price", drinkPrice);
        validateNonNegative("drinks_amount", drinksAmount);

        BigDecimal pizzaTotal = pizzaPrice.multiply(BigDecimal.valueOf(pizzaAmount));
        BigDecimal drinkTotal = drinkPrice.multiply(BigDecimal.valueOf(drinksAmount));
        return pizzaTotal.add(drinkTotal).add(DELIVERY_PRICE);
    }

    private static void validateNonNegative(String fieldName, BigDecimal value) {
        if (value.signum() < 0) {
            throw new ValidationException(
                    "Invalid " + fieldName + " value '" + value.toPlainString()
                            + "'. Expected a non-negative decimal number."
            );
        }
    }

    private static void validateNonNegative(String fieldName, int value) {
        if (value < 0) {
            throw new ValidationException(
                    "Invalid " + fieldName + " value '" + value + "'. Expected a non-negative integer."
            );
        }
    }
}
