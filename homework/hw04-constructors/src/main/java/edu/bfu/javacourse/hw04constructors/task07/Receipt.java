package edu.bfu.javacourse.hw04constructors.task07;

import edu.bfu.javacourse.hw04constructors.ValidationException;
import java.math.BigDecimal;
import java.util.Objects;

public final class Receipt {
    private Date date;
    private BigDecimal amount;
    private BigDecimal tax;

    public Receipt(Date date, BigDecimal amount, BigDecimal tax) {
        this.date = new Date(Objects.requireNonNull(date, "date must not be null"));
        this.amount = validateMoney(amount, "amount");
        this.tax = validateMoney(tax, "tax");
    }

    public Receipt(Receipt other) {
        this(Objects.requireNonNull(other, "other receipt must not be null").date, other.amount, other.tax);
    }

    public Date getDate() {
        return new Date(date);
    }

    public void setDate(Date date) {
        this.date = new Date(Objects.requireNonNull(date, "date must not be null"));
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = validateMoney(amount, "amount");
    }

    public BigDecimal getTax() {
        return tax;
    }

    public void setTax(BigDecimal tax) {
        this.tax = validateMoney(tax, "tax");
    }

    public String format() {
        return "Receipt[date=%s, amount=%s, tax=%s]"
                .formatted(date.format(), amount.toPlainString(), tax.toPlainString());
    }

    private static BigDecimal validateMoney(BigDecimal value, String fieldName) {
        if (value == null || value.signum() < 0) {
            throw new ValidationException(
                    "Invalid %s value '%s'. Expected a non-negative decimal number.".formatted(fieldName, value));
        }
        return value.stripTrailingZeros().scale() < 0 ? value.setScale(0) : value.stripTrailingZeros();
    }
}
