package edu.bfu.javacourse.hw04constructors.task08;

import edu.bfu.javacourse.hw04constructors.ValidationException;
import java.util.Objects;

public final class Laptop {
    private int ram;
    private double cpuClock;
    private String cpuModel;
    private String gpuModel;

    public Laptop(int ram, double cpuClock, String cpuModel, String gpuModel) {
        this.ram = validateRam(ram);
        this.cpuClock = validateCpuClock(cpuClock);
        this.cpuModel = validateText(cpuModel, "cpuModel");
        this.gpuModel = validateText(gpuModel, "gpuModel");
    }

    public Laptop(Laptop other) {
        this(Objects.requireNonNull(other, "other laptop must not be null").ram,
                other.cpuClock,
                other.cpuModel,
                other.gpuModel);
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = validateRam(ram);
    }

    public double getCpuClock() {
        return cpuClock;
    }

    public void setCpuClock(double cpuClock) {
        this.cpuClock = validateCpuClock(cpuClock);
    }

    public String getCpuModel() {
        return cpuModel;
    }

    public void setCpuModel(String cpuModel) {
        this.cpuModel = validateText(cpuModel, "cpuModel");
    }

    public String getGpuModel() {
        return gpuModel;
    }

    public void setGpuModel(String gpuModel) {
        this.gpuModel = validateText(gpuModel, "gpuModel");
    }

    public int comparePriorityTo(Laptop other) {
        Objects.requireNonNull(other, "other laptop must not be null");
        int ramComparison = Integer.compare(ram, other.ram);
        if (ramComparison != 0) {
            return ramComparison;
        }
        return Double.compare(cpuClock, other.cpuClock);
    }

    private static int validateRam(int value) {
        if (value <= 0) {
            throw new ValidationException("Invalid ram value '%s'. Expected a positive integer.".formatted(value));
        }
        return value;
    }

    private static double validateCpuClock(double value) {
        if (!Double.isFinite(value) || value <= 0.0d) {
            throw new ValidationException(
                    "Invalid cpuClock value '%s'. Expected a positive finite decimal number.".formatted(value));
        }
        return value;
    }

    private static String validateText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new ValidationException(
                    "Invalid %s value '%s'. Expected a non-blank string.".formatted(fieldName, value));
        }
        return value;
    }
}
