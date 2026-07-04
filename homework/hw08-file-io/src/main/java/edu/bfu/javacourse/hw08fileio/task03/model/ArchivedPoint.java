package edu.bfu.javacourse.hw08fileio.task03.model;

import edu.bfu.javacourse.hw08fileio.ValidationException;
import java.io.Serial;
import java.math.BigDecimal;

public record ArchivedPoint(double x, double y) implements ArchivedObject {

    @Serial
    private static final long serialVersionUID = 1L;

    public ArchivedPoint {
        if (!Double.isFinite(x) || !Double.isFinite(y)) {
            throw new ValidationException("Invalid point coordinate value. Expected finite numeric coordinates.");
        }
    }

    @Override
    public String describe() {
        return "ArchivedPoint{x=%s, y=%s}".formatted(
            BigDecimal.valueOf(x).stripTrailingZeros().toPlainString(),
            BigDecimal.valueOf(y).stripTrailingZeros().toPlainString()
        );
    }
}
