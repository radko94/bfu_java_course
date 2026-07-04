package edu.bfu.javacourse.hw07multilevelinheritance.account;

import edu.bfu.javacourse.hw07multilevelinheritance.Validation;
import edu.bfu.javacourse.hw07multilevelinheritance.ValidationException;

public class Account {
    private final String holderNames;
    private final String holderEgn;
    private final String currency;
    private final String type;

    public Account(String holderNames, String holderEgn, String currency, String type) {
        this.holderNames = Validation.requireNonBlank("holder names", holderNames);
        this.holderEgn = Validation.requireEgn(holderEgn);
        this.currency = Validation.requireNonBlank("currency", currency);
        this.type = Validation.requireNonBlank("account type", type);
    }

    protected String holderNames() {
        return holderNames;
    }

    protected String holderEgn() {
        return holderEgn;
    }

    protected String currency() {
        return currency;
    }

    protected String type() {
        return type;
    }

    public String showDetails() {
        return "Account{holderNames='" + holderNames + "', holderEgn='" + holderEgn + "', currency='" + currency + "', type='" + type + "'}";
    }

    protected static void requireActive(AccountStatus status) {
        if (status != AccountStatus.ACTIVE) {
            throw new ValidationException("Invalid account status '" + status + "'. Expected ACTIVE to perform this operation.");
        }
    }
}
