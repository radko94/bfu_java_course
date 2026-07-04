package edu.bfu.javacourse.hw01arrays;

import java.util.LinkedHashMap;
import java.util.Map;

final class ArrayTasks {
    private ArrayTasks() {
    }

    static ArrayStatistics statistics(int[] values) {
        long sum = 0;
        long product = 1;
        for (int value : values) {
            sum += value;
            product *= value;
        }
        return new ArrayStatistics(sum, product, (double) sum / values.length);
    }

    static int[] reverse(int[] values) {
        int[] result = new int[values.length];
        for (int index = 0; index < values.length; index++) {
            result[index] = values[values.length - 1 - index];
        }
        return result;
    }

    static int[] positiveEvenElements(int[] values) {
        int count = 0;
        for (int value : values) {
            if (value > 0 && value % 2 == 0) {
                count++;
            }
        }

        int[] result = new int[count];
        int targetIndex = 0;
        for (int value : values) {
            if (value > 0 && value % 2 == 0) {
                result[targetIndex++] = value;
            }
        }
        return result;
    }

    static MultipleArrays multiplesOfThreeAndFive(int[] values) {
        int multiplesOfThreeCount = 0;
        int multiplesOfFiveCount = 0;
        for (int value : values) {
            if (value % 3 == 0) {
                multiplesOfThreeCount++;
            }
            if (value % 5 == 0) {
                multiplesOfFiveCount++;
            }
        }

        int[] multiplesOfThree = new int[multiplesOfThreeCount];
        int[] multiplesOfFive = new int[multiplesOfFiveCount];
        int threeIndex = 0;
        int fiveIndex = 0;
        for (int value : values) {
            if (value % 3 == 0) {
                multiplesOfThree[threeIndex++] = value;
            }
            if (value % 5 == 0) {
                multiplesOfFive[fiveIndex++] = value;
            }
        }

        return new MultipleArrays(multiplesOfThree, multiplesOfFive);
    }

    static Map<Integer, Integer> occurrenceCounts(int[] values) {
        LinkedHashMap<Integer, Integer> occurrences = new LinkedHashMap<>();
        for (int value : values) {
            occurrences.merge(value, 1, Integer::sum);
        }
        return occurrences;
    }

    static ArrayExtrema extrema(int[] values) {
        int min = values[0];
        int max = values[0];
        for (int index = 1; index < values.length; index++) {
            if (values[index] < min) {
                min = values[index];
            }
            if (values[index] > max) {
                max = values[index];
            }
        }
        return new ArrayExtrema(min, max);
    }

    static int[] pairwiseSums(int[] first, int[] second) {
        if (first.length != second.length) {
            throw new ValidationException(
                    "Cannot build pairwise sums from arrays with different lengths: "
                            + first.length + " and " + second.length + "."
            );
        }

        int[] result = new int[first.length];
        for (int index = 0; index < first.length; index++) {
            result[index] = first[index] + second[index];
        }
        return result;
    }

    static int countPrimeNumbers(int[] values) {
        int count = 0;
        for (int value : values) {
            if (isPrime(value)) {
                count++;
            }
        }
        return count;
    }

    static int[] replaceEvenNumbersWithZero(int[] values) {
        int[] result = new int[values.length];
        for (int index = 0; index < values.length; index++) {
            result[index] = values[index] % 2 == 0 ? 0 : values[index];
        }
        return result;
    }

    static int[] adjacentPairSums(int[] values) {
        if (values.length % 2 != 0) {
            throw new ValidationException(
                    "Cannot build adjacent pair sums from an array with odd length: " + values.length + "."
            );
        }

        int[] result = new int[values.length / 2];
        for (int index = 0; index < values.length; index += 2) {
            result[index / 2] = values[index] + values[index + 1];
        }
        return result;
    }

    static boolean isPrime(int value) {
        if (value < 2) {
            return false;
        }
        if (value == 2) {
            return true;
        }
        if (value % 2 == 0) {
            return false;
        }

        for (int divisor = 3; divisor * divisor <= value; divisor += 2) {
            if (value % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}
