# hw06-inheritance

## Source

- document: `.resources/homework/javainheritance(1).docx`
- package root: `edu.bfu.javacourse.hw06inheritance`
- theme: single inheritance hierarchies

## Status

Implemented tasks `1` through `4` from the source document:

- `Atom` with 10 derived chemical-element classes
- `Figure` with 10 derived geometric-shape classes
- `Planet` with the 8 planets in the Solar System
- `Worker` with 5 derived worker-role classes

## Build And Test

```bash
./mvnw -q -f homework/hw06-inheritance/pom.xml verify
./mvnw -q -f homework/hw06-inheritance/pom.xml package
```

## How To Run

The module is packaged as an executable jar:

```bash
java -jar homework/hw06-inheritance/target/hw06-inheritance.jar --help
```

All four tasks are exposed as CLI commands. The source wording says to create objects in the main method and print them. This implementation maps that requirement to four no-argument commands that print representative objects for each hierarchy.

## Output And Validation Rules

- normal results are printed to standard output
- invalid CLI usage is printed to standard error
- success exits with code `0`
- validation or usage errors exit with code `2`
- unexpected runtime failures exit with code `1`

## Task Commands

### Task 01

Print the ten derived chemical elements.

```bash
java -jar homework/hw06-inheritance/target/hw06-inheritance.jar task01
```

Expected output starts with:

```text
Atom{name='Hydrogen', protons=1, electrons=1}
Atom{name='Helium', protons=2, electrons=2}
```

### Task 02

Print the ten derived figures with their dimensions, areas, and perimeters.

```bash
java -jar homework/hw06-inheritance/target/hw06-inheritance.jar task02
```

Expected output starts with:

```text
Circle{radius=3.0, area=28.274333882308138, perimeter=18.84955592153876}
SemiCircle{radius=4.0, area=25.132741228718345, perimeter=20.566370614359172}
```

### Task 03

Print the eight planets in the Solar System.

```bash
java -jar homework/hw06-inheritance/target/hw06-inheritance.jar task03
```

Expected output starts with:

```text
Planet{name='Mercury', diameterKm=4879.0, massKg=3.3011E23, type='terrestrial'}
Planet{name='Venus', diameterKm=12104.0, massKg=4.8675E24, type='terrestrial'}
```

### Task 04

Print the five derived worker roles.

```bash
java -jar homework/hw06-inheritance/target/hw06-inheritance.jar task04
```

Expected output starts with:

```text
Worker{names='Milena Ivanova', salary=1100, experienceYears=4, specialty='janitor'}
Worker{names='Petar Georgiev', salary=2100, experienceYears=9, specialty='accountant'}
```

## Invalid Input Behavior

The task commands themselves do not require user-entered numeric arguments, so invalid CLI behavior is limited to command misuse:

```bash
java -jar homework/hw06-inheritance/target/hw06-inheritance.jar missing
# stderr starts with: Command error:
# exit code: 2

java -jar homework/hw06-inheritance/target/hw06-inheritance.jar task01 extra
# stderr starts with: Command error: Unmatched argument (extra)
# exit code: 2
```

Model-level validation is still enforced and covered by tests for negative particle counts, invalid figure dimensions, invalid planet data, and invalid worker state.

## Interpretation Notes

- For task `2`, the assignment lists ten shapes and asks each class to calculate area and perimeter. Some figures are underspecified in the source, so this module uses explicit school-level formulas:
  - ellipse perimeter uses Ramanujan's approximation
  - trapezoid area uses two bases plus a provided height
  - rhombus uses side and height
  - pentagon is treated as a regular pentagon defined by side length
  - parallelogram uses base, side, and height
- The source only asks to create and print objects. To keep the module runnable and testable, the CLI prints deterministic sample objects instead of reading interactive input.

## Testing Notes

- the test suite covers CLI exit codes, output, and error handling
- geometry tests assert the formulas for all ten figure classes
- validation tests cover invalid construction for every hierarchy
