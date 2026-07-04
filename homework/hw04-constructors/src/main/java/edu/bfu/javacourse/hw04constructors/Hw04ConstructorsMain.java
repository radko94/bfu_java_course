package edu.bfu.javacourse.hw04constructors;

import java.io.PrintWriter;

public final class Hw04ConstructorsMain {
    private Hw04ConstructorsMain() {
    }

    public static void main(String[] args) {
        int exitCode = Hw04ConstructorsCli.execute(
                args,
                new PrintWriter(System.out, true),
                new PrintWriter(System.err, true));
        System.exit(exitCode);
    }
}
