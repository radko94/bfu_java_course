package edu.bfu.javacourse.hw03classes.task08;

import edu.bfu.javacourse.hw03classes.OutputFormats;
import edu.bfu.javacourse.hw03classes.ValidationException;

public record Laptop(int ram, double cpuClock, String cpuModel, String gpuModel) {
    public Laptop {
        if (ram <= 0) {
            throw new ValidationException("Invalid ram value '%d'. Expected an integer greater than 0.".formatted(ram));
        }
        if (cpuClock <= 0.0) {
            throw new ValidationException(
                    "Invalid cpuClock value '%s'. Expected a decimal number greater than 0."
                            .formatted(OutputFormats.formatDouble(cpuClock))
            );
        }
        cpuModel = requireNonBlank("cpuModel", cpuModel);
        gpuModel = requireNonBlank("gpuModel", gpuModel);
    }

    public int compareTo(Laptop other) {
        int ramComparison = Integer.compare(ram, other.ram());
        if (ramComparison != 0) {
            return ramComparison;
        }
        return Double.compare(cpuClock, other.cpuClock());
    }

    public String formatForPrint() {
        return "Laptop[ram=%dGB, cpuClock=%sGHz, cpuModel=%s, gpuModel=%s]"
                .formatted(ram, OutputFormats.formatDouble(cpuClock), cpuModel, gpuModel);
    }

    private static String requireNonBlank(String fieldName, String value) {
        if (value == null || value.isBlank()) {
            throw new ValidationException(
                    "Invalid %s value '%s'. Expected a non-blank string."
                            .formatted(fieldName, value)
            );
        }
        return value;
    }
}
