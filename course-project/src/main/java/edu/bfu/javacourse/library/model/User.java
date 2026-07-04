package edu.bfu.javacourse.library.model;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public final class User implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private final UUID id;
    private final String username;
    private final String email;
    private final String passwordHash;
    private final LocalDate registrationDate;
    private final BigDecimal deposit;

    public User(
        UUID id,
        String username,
        String email,
        String passwordHash,
        LocalDate registrationDate,
        BigDecimal deposit
    ) {
        this.id = Objects.requireNonNull(id, "id");
        this.username = Objects.requireNonNull(username, "username");
        this.email = Objects.requireNonNull(email, "email");
        this.passwordHash = Objects.requireNonNull(passwordHash, "passwordHash");
        this.registrationDate = Objects.requireNonNull(registrationDate, "registrationDate");
        this.deposit = Objects.requireNonNull(deposit, "deposit");
    }

    public UUID id() {
        return id;
    }

    public String username() {
        return username;
    }

    public String email() {
        return email;
    }

    public String passwordHash() {
        return passwordHash;
    }

    public LocalDate registrationDate() {
        return registrationDate;
    }

    public BigDecimal deposit() {
        return deposit;
    }

    public User withDeposit(BigDecimal updatedDeposit) {
        return new User(id, username, email, passwordHash, registrationDate, updatedDeposit);
    }

    @Override
    public String toString() {
        return "User[id=" + id
            + ", username=" + username
            + ", email=" + email
            + ", registrationDate=" + registrationDate
            + ", deposit=" + deposit.toPlainString()
            + "]";
    }
}
