# hw07-multilevel-inheritance

## Source

- document: `.resources/homework/javamultiinherianceexercise(1).docx`
- package root: `edu.bfu.javacourse.hw07multilevelinheritance`
- theme: multilevel inheritance in valid Java form

## Status

Implemented tasks `1` through `3` from the source document:

- `Animal -> Cat -> breed classes`
- `Account -> SavingAccount/PaymentAccount -> BalanceS/BalanceP`
- `Vessel -> Ship -> CargoShip/PassengerShip`

## Build And Test

```bash
./mvnw -q -f homework/hw07-multilevel-inheritance/pom.xml verify
./mvnw -q -f homework/hw07-multilevel-inheritance/pom.xml package
```

## How To Run

The module is packaged as an executable jar:

```bash
java -jar homework/hw07-multilevel-inheritance/target/hw07-multilevel-inheritance.jar --help
```

The source wording describes object construction and method calls in `main`. This implementation maps that to deterministic CLI commands that print the required hierarchies and the account-operation results.

## Output And Validation Rules

- normal results are printed to standard output
- invalid CLI usage is printed to standard error
- success exits with code `0`
- validation or usage errors exit with code `2`
- unexpected runtime failures exit with code `1`

## Task Commands

### Task 01

Print the breed hierarchy objects.

```bash
java -jar homework/hw07-multilevel-inheritance/target/hw07-multilevel-inheritance.jar task01
```

Expected output:

```text
Siamese{species='dog', animalClass='mammal', breed='Siamese', name='Luna', age=3}
Persian{species='dog', animalClass='mammal', breed='Persian', name='Milo', age=2}
MaineCoon{species='dog', animalClass='mammal', breed='Maine Coon', name='Oscar', age=5}
```

### Task 02

Print the two balance objects and execute the required `depositMoney()` and `pay()` operations.

```bash
java -jar homework/hw07-multilevel-inheritance/target/hw07-multilevel-inheritance.jar task02
```

Expected output:

```text
SavingAccount{holderNames='Elena Petrova', holderEgn='8602151234', currency='BGN', type='saving', minimumSum=200, tax=2, status=ACTIVE}
BalanceS{amount=750}
PaymentAccount{holderNames='Ivan Stoyanov', holderEgn='9001014321', currency='BGN', type='payment', minimumSum=50, tax=3, status=ACTIVE}
BalanceP{amount=317}
```

### Task 03

Print one cargo ship and one passenger ship.

```bash
java -jar homework/hw07-multilevel-inheritance/target/hw07-multilevel-inheritance.jar task03
```

Expected output:

```text
CargoShip{type='cargo ship', company='Black Sea Cargo', volume=12000, name='Burgas Trader'}
PassengerShip{type='passenger ship', company='Blue Danube Cruises', volume=850, name='Sea Harmony'}
```

## Invalid Input Behavior

The task commands do not require runtime arguments, so invalid CLI behavior is limited to command misuse:

```bash
java -jar homework/hw07-multilevel-inheritance/target/hw07-multilevel-inheritance.jar missing
# stderr starts with: Command error:
# exit code: 2

java -jar homework/hw07-multilevel-inheritance/target/hw07-multilevel-inheritance.jar task01 extra
# stderr starts with: Command error: Unmatched argument (extra)
# exit code: 2
```

Model-level validation is still enforced and covered by tests for blank names, malformed EGN values, blocked-account operations, non-positive deposits, invalid payment attempts, and invalid vessel data.

## Interpretation Notes

- Task `1` contains a literal instruction to set the inherited `Animal` fields in `Cat` to `"dog"` and `"mammal"`. That is semantically inconsistent for a cat hierarchy, but this module preserves the literal source wording and documents it explicitly.
- Task `2` does not define operational failure rules. This module uses the following explicit interpretation so the hierarchy has defensible state transitions:
  - `depositMoney(int amount)` requires an active account and a positive amount
  - `pay(int amount)` in `BalanceP` deducts both the payment amount and the configured `tax`
  - `pay(int amount)` rejects operations that would drop the remaining balance below `min_sum`
  - initial balances must be greater than or equal to `min_sum`
- `holder_egn` is modeled as a 10-digit string so leading zeroes remain valid.

## Testing Notes

- the test suite covers CLI exit codes, output, and error handling
- account tests cover successful deposit and payment flows plus blocked and invalid operations
- hierarchy tests cover the overridden `show()` methods and validation failures for all three tasks
