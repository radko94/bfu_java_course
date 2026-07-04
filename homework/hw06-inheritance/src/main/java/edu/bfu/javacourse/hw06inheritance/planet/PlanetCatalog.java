package edu.bfu.javacourse.hw06inheritance.planet;

import java.util.List;

public final class PlanetCatalog {
    private PlanetCatalog() {
    }

    public static List<Planet> solarSystem() {
        return List.of(
                new Mercury(),
                new Venus(),
                new Earth(),
                new Mars(),
                new Jupiter(),
                new Saturn(),
                new Uranus(),
                new Neptune()
        );
    }
}

final class Mercury extends Planet {
    Mercury() {
        super("Mercury", 4879.0d, 3.3011E23d, "terrestrial");
    }
}

final class Venus extends Planet {
    Venus() {
        super("Venus", 12104.0d, 4.8675E24d, "terrestrial");
    }
}

final class Earth extends Planet {
    Earth() {
        super("Earth", 12742.0d, 5.97237E24d, "terrestrial");
    }
}

final class Mars extends Planet {
    Mars() {
        super("Mars", 6779.0d, 6.4171E23d, "terrestrial");
    }
}

final class Jupiter extends Planet {
    Jupiter() {
        super("Jupiter", 139820.0d, 1.8982E27d, "gas giant");
    }
}

final class Saturn extends Planet {
    Saturn() {
        super("Saturn", 116460.0d, 5.6834E26d, "gas giant");
    }
}

final class Uranus extends Planet {
    Uranus() {
        super("Uranus", 50724.0d, 8.6810E25d, "ice giant");
    }
}

final class Neptune extends Planet {
    Neptune() {
        super("Neptune", 49244.0d, 1.02413E26d, "ice giant");
    }
}
