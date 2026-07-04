package edu.bfu.javacourse.hw07multilevelinheritance.account;

import edu.bfu.javacourse.hw07multilevelinheritance.ValidationException;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AccountSamplesTest {
    @Test
    void returnsDemonstrationOutputAfterDepositAndPay() {
        List<String> lines = AccountSamples.demonstrationOutput();

        assertEquals(4, lines.size());
        assertEquals(
                "SavingAccount{holderNames='Elena Petrova', holderEgn='8602151234', currency='BGN', type='saving', minimumSum=200, tax=2, status=ACTIVE}",
                lines.get(0)
        );
        assertEquals("BalanceS{amount=750}", lines.get(1));
        assertEquals(
                "PaymentAccount{holderNames='Ivan Stoyanov', holderEgn='9001014321', currency='BGN', type='payment', minimumSum=50, tax=3, status=ACTIVE}",
                lines.get(2)
        );
        assertEquals("BalanceP{amount=317}", lines.get(3));
    }

    @Test
    void validatesAccountFieldsAndInitialBalances() {
        assertEquals(
                "Invalid holder names. Expected a non-blank value.",
                assertThrows(ValidationException.class, () -> new Account(" ", "1234567890", "BGN", "saving")).getMessage()
        );
        assertEquals(
                "Invalid holder EGN value '123'. Expected exactly 10 digits.",
                assertThrows(ValidationException.class, () -> new Account("X", "123", "BGN", "saving")).getMessage()
        );
        assertEquals(
                "Invalid amount value '10'. Expected an initial balance greater than or equal to the minimum sum.",
                assertThrows(ValidationException.class, () -> new BalanceS("X", "1234567890", "BGN", 20, 1, AccountStatus.ACTIVE, 10)).getMessage()
        );
        assertEquals(
                "Invalid minimum sum value '-1'. Expected zero or a positive integer.",
                assertThrows(ValidationException.class, () -> new SavingAccount("X", "1234567890", "BGN", -1, 1, AccountStatus.ACTIVE)).getMessage()
        );
    }

    @Test
    void supportsDepositsAndPaymentsAndRejectsInvalidOperations() {
        BalanceS savings = new BalanceS("Saver", "1111111111", "BGN", 100, 2, AccountStatus.ACTIVE, 100);
        BalanceP payment = new BalanceP("Payer", "2222222222", "BGN", 20, 3, AccountStatus.ACTIVE, 80);
        BalanceP blocked = new BalanceP("Blocked", "3333333333", "BGN", 20, 3, AccountStatus.BLOCKED, 80);
        SavingAccount savingAccount = new SavingAccount("Saver", "1111111111", "BGN", 100, 2, AccountStatus.ACTIVE);

        savings.depositMoney(50);
        payment.depositMoney(20);
        payment.pay(30);

        assertEquals("BalanceS{amount=150}", savings.showBalance());
        assertEquals("BalanceP{amount=67}", payment.showBalance());
        assertEquals(
                "Account{holderNames='Base Holder', holderEgn='4444444444', currency='EUR', type='base'}",
                new Account("Base Holder", "4444444444", "EUR", "base").showDetails()
        );
        assertEquals(
                "SavingAccount{holderNames='Saver', holderEgn='1111111111', currency='BGN', type='saving', minimumSum=100, tax=2, status=ACTIVE}",
                savingAccount.showDetails()
        );
        assertEquals(100, savingAccount.minimumSum());
        assertEquals(2, savingAccount.tax());
        assertEquals(AccountStatus.ACTIVE, savingAccount.status());
        assertEquals(
                "Invalid deposit amount value '0'. Expected a positive integer.",
                assertThrows(ValidationException.class, () -> savings.depositMoney(0)).getMessage()
        );
        assertEquals(
                "Invalid payment amount value '0'. Expected a positive integer.",
                assertThrows(ValidationException.class, () -> payment.pay(0)).getMessage()
        );
        assertEquals(
                "Invalid payment amount value '60'. Expected the remaining balance after tax to stay at or above the minimum sum.",
                assertThrows(ValidationException.class, () -> payment.pay(60)).getMessage()
        );
        assertEquals(
                "Invalid amount value '10'. Expected an initial balance greater than or equal to the minimum sum.",
                assertThrows(ValidationException.class, () -> new BalanceP("Payer", "2222222222", "BGN", 20, 3, AccountStatus.ACTIVE, 10)).getMessage()
        );
        assertEquals(
                "Invalid account status 'BLOCKED'. Expected ACTIVE to perform this operation.",
                assertThrows(ValidationException.class, () -> blocked.depositMoney(10)).getMessage()
        );
        assertEquals(
                "Invalid account status 'BLOCKED'. Expected ACTIVE to perform this operation.",
                assertThrows(ValidationException.class, () -> blocked.pay(10)).getMessage()
        );
    }
}
