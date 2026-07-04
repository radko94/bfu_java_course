package edu.bfu.javacourse.hw07multilevelinheritance.account;

import java.util.List;

public final class AccountSamples {
    private AccountSamples() {
    }

    public static List<String> demonstrationOutput() {
        BalanceS savings = new BalanceS("Elena Petrova", "8602151234", "BGN", 200, 2, AccountStatus.ACTIVE, 600);
        BalanceP payment = new BalanceP("Ivan Stoyanov", "9001014321", "BGN", 50, 3, AccountStatus.ACTIVE, 300);

        savings.depositMoney(150);
        payment.depositMoney(100);
        payment.pay(80);

        return List.of(
                savings.showDetails(),
                savings.showBalance(),
                payment.showDetails(),
                payment.showBalance()
        );
    }
}

enum AccountStatus {
    ACTIVE,
    BLOCKED
}

class SavingAccount extends Account {
    private final int minimumSum;
    private final int tax;
    private final AccountStatus status;

    SavingAccount(String holderNames, String holderEgn, String currency, int minimumSum, int tax, AccountStatus status) {
        super(holderNames, holderEgn, currency, "saving");
        this.minimumSum = edu.bfu.javacourse.hw07multilevelinheritance.Validation.requireNonNegative("minimum sum", minimumSum);
        this.tax = edu.bfu.javacourse.hw07multilevelinheritance.Validation.requireNonNegative("tax", tax);
        this.status = java.util.Objects.requireNonNull(status, "status");
    }

    protected int minimumSum() {
        return minimumSum;
    }

    protected int tax() {
        return tax;
    }

    protected AccountStatus status() {
        return status;
    }

    @Override
    public String showDetails() {
        return "SavingAccount{holderNames='" + holderNames() + "', holderEgn='" + holderEgn()
                + "', currency='" + currency() + "', type='" + type()
                + "', minimumSum=" + minimumSum + ", tax=" + tax + ", status=" + status + "}";
    }
}

class PaymentAccount extends Account {
    private final int minimumSum;
    private final int tax;
    private final AccountStatus status;

    PaymentAccount(String holderNames, String holderEgn, String currency, int minimumSum, int tax, AccountStatus status) {
        super(holderNames, holderEgn, currency, "payment");
        this.minimumSum = edu.bfu.javacourse.hw07multilevelinheritance.Validation.requireNonNegative("minimum sum", minimumSum);
        this.tax = edu.bfu.javacourse.hw07multilevelinheritance.Validation.requireNonNegative("tax", tax);
        this.status = java.util.Objects.requireNonNull(status, "status");
    }

    protected int minimumSum() {
        return minimumSum;
    }

    protected int tax() {
        return tax;
    }

    protected AccountStatus status() {
        return status;
    }

    @Override
    public String showDetails() {
        return "PaymentAccount{holderNames='" + holderNames() + "', holderEgn='" + holderEgn()
                + "', currency='" + currency() + "', type='" + type()
                + "', minimumSum=" + minimumSum + ", tax=" + tax + ", status=" + status + "}";
    }
}

final class BalanceS extends SavingAccount {
    private int amount;

    BalanceS(String holderNames, String holderEgn, String currency, int minimumSum, int tax, AccountStatus status, int amount) {
        super(holderNames, holderEgn, currency, minimumSum, tax, status);
        this.amount = edu.bfu.javacourse.hw07multilevelinheritance.Validation.requireNonNegative("amount", amount);
        if (amount < minimumSum()) {
            throw new edu.bfu.javacourse.hw07multilevelinheritance.ValidationException(
                    "Invalid amount value '" + amount + "'. Expected an initial balance greater than or equal to the minimum sum."
            );
        }
    }

    void depositMoney(int amount) {
        requireActive(status());
        this.amount += edu.bfu.javacourse.hw07multilevelinheritance.Validation.requirePositive("deposit amount", amount);
    }

    String showBalance() {
        return "BalanceS{amount=" + amount + "}";
    }
}

final class BalanceP extends PaymentAccount {
    private int amount;

    BalanceP(String holderNames, String holderEgn, String currency, int minimumSum, int tax, AccountStatus status, int amount) {
        super(holderNames, holderEgn, currency, minimumSum, tax, status);
        this.amount = edu.bfu.javacourse.hw07multilevelinheritance.Validation.requireNonNegative("amount", amount);
        if (amount < minimumSum()) {
            throw new edu.bfu.javacourse.hw07multilevelinheritance.ValidationException(
                    "Invalid amount value '" + amount + "'. Expected an initial balance greater than or equal to the minimum sum."
            );
        }
    }

    void depositMoney(int amount) {
        requireActive(status());
        this.amount += edu.bfu.javacourse.hw07multilevelinheritance.Validation.requirePositive("deposit amount", amount);
    }

    void pay(int amount) {
        requireActive(status());
        int paymentAmount = edu.bfu.javacourse.hw07multilevelinheritance.Validation.requirePositive("payment amount", amount);
        int projectedAmount = this.amount - paymentAmount - tax();
        if (projectedAmount < minimumSum()) {
            throw new edu.bfu.javacourse.hw07multilevelinheritance.ValidationException(
                    "Invalid payment amount value '" + amount + "'. Expected the remaining balance after tax to stay at or above the minimum sum."
            );
        }
        this.amount = projectedAmount;
    }

    String showBalance() {
        return "BalanceP{amount=" + amount + "}";
    }
}
