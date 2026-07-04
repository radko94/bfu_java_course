package edu.bfu.javacourse.hw06inheritance.atom;

import java.util.List;

public final class AtomCatalog {
    private AtomCatalog() {
    }

    public static List<Atom> defaultElements() {
        return List.of(
                new Hydrogen(),
                new Helium(),
                new Lithium(),
                new Beryllium(),
                new Boron(),
                new Carbon(),
                new Nitrogen(),
                new Oxygen(),
                new Fluorine(),
                new Neon()
        );
    }
}

final class Hydrogen extends Atom {
    Hydrogen() {
        super("Hydrogen", 1, 1);
    }
}

final class Helium extends Atom {
    Helium() {
        super("Helium", 2, 2);
    }
}

final class Lithium extends Atom {
    Lithium() {
        super("Lithium", 3, 3);
    }
}

final class Beryllium extends Atom {
    Beryllium() {
        super("Beryllium", 4, 4);
    }
}

final class Boron extends Atom {
    Boron() {
        super("Boron", 5, 5);
    }
}

final class Carbon extends Atom {
    Carbon() {
        super("Carbon", 6, 6);
    }
}

final class Nitrogen extends Atom {
    Nitrogen() {
        super("Nitrogen", 7, 7);
    }
}

final class Oxygen extends Atom {
    Oxygen() {
        super("Oxygen", 8, 8);
    }
}

final class Fluorine extends Atom {
    Fluorine() {
        super("Fluorine", 9, 9);
    }
}

final class Neon extends Atom {
    Neon() {
        super("Neon", 10, 10);
    }
}
