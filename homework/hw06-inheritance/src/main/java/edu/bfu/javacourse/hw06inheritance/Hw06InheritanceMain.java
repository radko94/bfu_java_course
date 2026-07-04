package edu.bfu.javacourse.hw06inheritance;

import java.io.PrintWriter;

public final class Hw06InheritanceMain {
    private Hw06InheritanceMain() {
    }

    public static void main(String[] args) {
        int exitCode = Hw06InheritanceCli.execute(
                args,
                new PrintWriter(System.out, true),
                new PrintWriter(System.err, true)
        );
        System.exit(exitCode);
    }
}
