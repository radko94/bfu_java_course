package edu.bfu.javacourse.hw00basics;

public final class DivisibleBySevenCounter {
    private DivisibleBySevenCounter() {
    }

    public static int countFromMinusOneTo(int inclusiveNegativeEnd) {
        if (inclusiveNegativeEnd >= 0) {
            throw new ValidationException(
                    "Invalid end value '" + inclusiveNegativeEnd + "'. Expected a negative integer."
            );
        }

        int count = 0;
        for (int value = -1; value >= inclusiveNegativeEnd; value--) {
            if (value % 7 == 0) {
                count++;
            }
        }
        return count;
    }
}
